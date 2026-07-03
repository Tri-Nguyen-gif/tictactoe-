package com.mycompany.tic_tac_toe;

public class Game {

    public enum GameResult {
        INVALID_MOVE,   
        CELL_OCCUPIED,  
        CONTINUE,       
        DRAW,           
        WON             
    }

    private final Board board;
    private final int humanId;
    private final ComputerPlayer computer;


    public Game(Board board, int humanId, ComputerPlayer computer) {
        this.board = board;
        this.humanId = humanId;
        this.computer = computer;
    }

    public GameResult applyHumanMove(int position) {
        if (!board.isValidMove(position) && isOutOfRange(position)) {
            return GameResult.INVALID_MOVE;
        }
        if (!board.isValidMove(position)) {
            return GameResult.CELL_OCCUPIED;
        }
        board.updateCell(position, humanId);
        return evaluateAfterMove(humanId);
    }

    public GameResult applyComputerMove() {
        computer.makeMove(board);
        return evaluateAfterMove(computer.getId());
    }

    public boolean isHumanTurnFirst() {
        return true; 
    }

    public String getBoardSnapshot() {
        return board.serialize();
    }

    public String renderBoard() {
        return board.display();
    }

    private GameResult evaluateAfterMove(int playerId) {
        int winner = board.checkWinner();
        if (winner == playerId) {
            return GameResult.WON;
        }
        if (board.isFull()) {
            return GameResult.DRAW;
        }
        return GameResult.CONTINUE;
    }

    private boolean isOutOfRange(int position) {
        int totalCells = board.getSize() * board.getSize();
        return position < 1 || position > totalCells;
    }
}