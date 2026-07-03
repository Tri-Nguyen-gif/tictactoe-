
package com.mycompany.tic_tac_toe;

public class ComputerPlayer extends Player{
    public ComputerPlayer (int id) {
        super(id);
    }
    
    @Override
    public void makeMove(Board board) {
        boolean moveAgreed= false;
        int i=1;
        int totalCells = board.getSize() * board.getSize();
        while (moveAgreed == false && i<=totalCells) {
            moveAgreed= board.updateCell(i, id);
            i++;
        }
    }
}
