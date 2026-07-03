package com.mycompany.tic_tac_toe.socket;

import com.mycompany.tic_tac_toe.*;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) throws IOException {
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

    private static String send(String host, int port, String message) throws IOException {
        Socket socket = new Socket(host, port);
        try {
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out.println(message);
            return in.readLine();
        } catch (IOException e) {
            System.err.println("Error communicating with server: " + e.getMessage());
            throw e;
        }
         finally {
            socket.close();
        }
    }
}