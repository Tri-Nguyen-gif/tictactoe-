package com.mycompany.tic_tac_toe.http;


import com.mycompany.tic_tac_toe.*;
import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import java.io.*;
import java.net.InetSocketAddress;

public class HttpServerTerminal {
        public static void main(String[] args) throws IOException {
        int port = 5000;

        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/game", new HttpHandler() {
            @Override
            public void handle(HttpExchange exchange) throws IOException {
                exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
                exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "POST, OPTIONS");
                exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type, Authorization");
                if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
                    exchange.sendResponseHeaders(204, -1);
                    return;
                }
                if ("POST".equalsIgnoreCase(exchange.getRequestMethod())){
                    InputStream is= exchange.getRequestBody();
                    String request = new String(is.readAllBytes());
                    is.close();

                    String response = handleGameLogic(request);
                    byte[] responseBytes = response.getBytes();
                    exchange.sendResponseHeaders(200, responseBytes.length);
                    OutputStream os = exchange.getResponseBody();
                    os.write(responseBytes);
                    os.close();

                } else {
                    exchange.sendResponseHeaders(405, -1); 
                }
            }
        });
        server.setExecutor(null);
        System.out.println("HTTP Server listening on port " + port + " at /game");
        server.start();
    }

    private static String handleGameLogic(String request) {
        if (request.equals("NEW")) {
            Board board = new TicTacToeBoard(3);
            return "CONTINUE;" + board.serialize();
        }

        int sep = request.lastIndexOf(';');
        String boardString = request.substring(0, sep);
        int move = Integer.parseInt(request.substring(sep + 1));

        Board board = new TicTacToeBoard(3);
        board.deserialize(boardString);
        Game game = new Game(board, 1, new ComputerPlayer(2));

        Game.GameResult result = game.applyHumanMove(move);

        if (result == Game.GameResult.INVALID_MOVE) return "INVALID_MOVE;" + game.getBoardSnapshot();
        if (result == Game.GameResult.CELL_OCCUPIED) return "CELL_OCCUPIED;" + game.getBoardSnapshot();
        if (result == Game.GameResult.WON) return "HUMAN_WON;" + game.getBoardSnapshot();
        if (result == Game.GameResult.DRAW) return "DRAW;" + game.getBoardSnapshot();

        result = game.applyComputerMove();
        if (result == Game.GameResult.WON) return "COMPUTER_WON;" + game.getBoardSnapshot();
        if (result == Game.GameResult.DRAW) return "DRAW;" + game.getBoardSnapshot();
        return "CONTINUE;" + game.getBoardSnapshot();
    }    
}
