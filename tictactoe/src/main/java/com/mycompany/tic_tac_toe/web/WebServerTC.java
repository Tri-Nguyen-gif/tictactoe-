package com.mycompany.tic_tac_toe.web;

import com.mycompany.tic_tac_toe.*;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;


import java.io.*;

@WebServlet("/game")
public class WebServerTC extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "POST, GET, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
        response.setContentType("text/plain; charset=UTF-8");

        StringBuilder sb = new StringBuilder();
        String line;
        try (BufferedReader reader = request.getReader()) {
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
        }
        String requestMess = sb.toString().trim();
        String responseMess = handleGameLogic(requestMess);
        response.getWriter().write(responseMess);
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
