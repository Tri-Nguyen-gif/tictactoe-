package com.mycompany.tic_tac_toe.socket;

import com.mycompany.tic_tac_toe.*;

import java.io.*;
import java.net.*;

public class Server {

    public static void main(String[] args) throws IOException {
        int port = 5000;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server listening on port " + port);

            while (true) {
                try (Socket socket = serverSocket.accept();
                     BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                     PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

                    String request = in.readLine();
                    out.println(handle(request));
                }
            }
        } catch (IOException e) {
            System.err.println("Error starting server: " + e.getMessage());
        }
    }

    private static String handle(String request) {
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