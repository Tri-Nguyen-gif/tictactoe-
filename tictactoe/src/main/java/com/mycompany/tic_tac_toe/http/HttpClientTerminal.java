package com.mycompany.tic_tac_toe.http;
import com.mycompany.tic_tac_toe.*;

import java.io.*;
import java.net.*;
import java.util.Scanner;
import java.net.http.*;

public class HttpClientTerminal {
    private static final HttpClient httpClient = HttpClient.newHttpClient();
    public static void main(String[] args) throws IOException, InterruptedException {
        String host = "localhost";
        int port = 5000;

        System.out.println("Hello!");

        Board board = new TicTacToeBoard(3);
        String newGameResponse = send(host, port, "NEW");
        String initialBoardString = newGameResponse.split(";", 2)[1];
        board.deserialize(initialBoardString);
        System.out.print(board.display());

        Scanner scanner = new Scanner(System.in);
        try {
            while (true) {
                System.out.println("Player#1's turn");
                String line = scanner.nextLine();

                if (line.equals("q")) {
                    System.out.println("End of the game");
                    return;
                }

                int move;
                try {
                    move = Integer.parseInt(line.trim());
                } catch (NumberFormatException e) {
                    System.out.println("Please, input a valid number [1-9]");
                    continue;
                }

                String moveResponse = send(host, port, board.serialize() + ";" + move);
                String status = moveResponse.split(";", 2)[0];
                String newBoardString = moveResponse.split(";", 2)[1];
                board.deserialize(newBoardString);

                if (status.equals("INVALID_MOVE")) {
                    System.out.println("Please, input a valid number [1-9]");
                } else if (status.equals("CELL_OCCUPIED")) {
                    System.out.println("The cell is occupied!");
                } else if (status.equals("HUMAN_WON")) {
                    System.out.print(board.display());
                    System.out.println("Player#1 won!");
                    return;
                } else if (status.equals("COMPUTER_WON")) {
                    System.out.print(board.display());
                    System.out.println("Player#2 won!");
                    return;
                } else if (status.equals("DRAW")) {
                    System.out.print(board.display());
                    System.out.println("It is a draw!");
                    return;
                } else {
                    System.out.print(board.display());
                }
            }
        } finally {
            scanner.close();
        }
    }

    private static String send(String host, int port, String message) throws IOException, InterruptedException {
        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create("http://" + host + ":" + port + "/game"))
                .header("Content-Type", "text/plain")
                .POST(HttpRequest.BodyPublishers.ofString(message))
                .build();
        HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }
}