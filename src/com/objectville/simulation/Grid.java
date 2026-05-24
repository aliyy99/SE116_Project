package com.objectville.simulation;

import com.objectville.model.Cell;

import java.util.ArrayList;

public class Grid {
    private Cell[][] cells;
    private int rows,columns;

    public Grid( int rows, int columns) {
        this.cells = new Cell[rows][columns];
        this.rows = rows;
        this.columns = columns;
    }

    public int getRows() {
        return rows;
    }

    public int getColumns() {
        return columns;
    }

    public Cell[][] getCells() {
        return cells;
    }
    public Cell getCell(int r,int c){
        if(isValid(r,c)) return cells[r][c];
        return null;
    }
    public ArrayList<Cell> getNeighbors(int r,int c){
        ArrayList<Cell> neighbors=new ArrayList<>();
        int[][] directions={{-1,0},{0,1},{1,0},{0,-1}};

        for(int[] direction:directions){
                int targetX=r+direction[0];
                int targetY=c+direction[1];

                if(isValid(targetX,targetY)){
                    neighbors.add(cells[targetX][targetY]);
                }

        }
        return neighbors;
    }

    public boolean isValid(int r, int c){
        return r>=0 && r<rows && c>=0 && c<columns;
    }
}
