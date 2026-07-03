package com.mycompany.tic_tac_toe;

public abstract class Board {
    protected int[][] cells;
    protected int size;
    
    public Board(int size) {
        this.size = size;
        this.cells= new int [size][size];
    }
    
    
    public int getSize() {
        return size;
    }

    public int getCell(int row, int col) {
        return cells[row][col];
    }

    public boolean isFull() {
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (cells[row][col] == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    protected int[] mapPositionToRowCol(int position) {
        int row = (position - 1) / size;
        int col = (position - 1) % size;
        return new int[]{row, col};
    }

    public boolean isValidMove(int position) {
        if (position < 1 || position > size * size) {
            return false;
        }
        int[] rowCol = mapPositionToRowCol(position);
        return cells[rowCol[0]][rowCol[1]] == 0;
    }

    public boolean updateCell(int position, int value) {
        if (!isValidMove(position)) {
            return false;
        }
        int[] rowCol = mapPositionToRowCol(position);
        cells[rowCol[0]][rowCol[1]] = value;
        return true;
    }

    public String serialize() {
        StringBuilder sb = new StringBuilder();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                sb.append(cells[row][col]);
                sb.append(",");
            }
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1); 
        }
        return sb.toString();

    }

    public void deserialize(String data) {
        String[] values = data.split(",");
        for (int i = 0; i < values.length && i < size * size; i++) {
            int row = i / size;
            int col = i % size;
            cells[row][col] = Integer.parseInt(values[i].trim());
        }
    }
    public abstract String display();
    public abstract int checkWinner();
}
