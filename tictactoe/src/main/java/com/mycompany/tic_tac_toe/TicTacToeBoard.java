package com.mycompany.tic_tac_toe;

public class TicTacToeBoard extends Board {
    public TicTacToeBoard(int size) {
        super(size);
    }

    @Override
    public String display() {
        StringBuilder sb = new StringBuilder();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                int cellValue = cells[row][col];
                if (cellValue == 0) {
                    sb.append(" ");
                } else if (cellValue == 1) {
                    sb.append("X");
                } else if (cellValue == 2) {
                    sb.append("O");
                }
                if (col < size - 1) {
                    sb.append("|");
                }
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    @Override
    public int checkWinner() {
        for (int row =0; row < size; row++){
            int first = cells[row][0];
            if (first != 0) {
                boolean win = true;
                for (int col = 1; col < size; col++) {
                    if (cells[row][col] != first) {
                        win = false;
                        break;
                    }
                }
                if (win) {
                    return first;
                }
            }
        }

        for (int col = 0; col < size; col++) {
            int first = cells[0][col];
            if (first != 0) {
                boolean win = true;
                for (int row = 1; row < size; row++) {
                    if (cells[row][col] != first) {
                        win = false;
                        break;
                    }
                }
                if (win) {
                    return first;
                }
            }
        }

        int firstDiag= cells[0][0];
        if (firstDiag != 0) {
            boolean win = true;
            for (int i = 1; i < size; i++) {
                if (cells[i][i] != firstDiag) {
                    win = false;
                    break;
                }
            }
            if (win) {
                return firstDiag;
            }
        }

        int firstAnti= cells[0][size - 1];
        if (firstAnti != 0) {
            boolean win = true;
            for (int i = 1; i < size; i++) {
                if (cells[i][size - 1 - i] != firstAnti) {
                    win = false;
                    break;
                }
            }
            if (win) {
                return firstAnti;
            }
        }
        return 0;
    }
}