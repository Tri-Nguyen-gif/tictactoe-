
package com.mycompany.tic_tac_toe;


public abstract class Player {
    protected int id;
    
    public Player(int id) {
        this.id=id;
    }
    
    public int getId() {
        return id;
    }
    
    public abstract void makeMove(Board board);
}
