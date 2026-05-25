package com.objectville.model;

public class Empty extends Cell {

    public Empty(int row, int col) {
        super(row, col);
    }

    @Override
    public String getSymbol() {
        return "E";
    }

    @Override
    public void update() {
//The content should be left blank because empty path has no level and will not change over time.
    }

    @Override
    public void accumulate() {
//The content should be left blank because empty path does not generate a resource.
    }

}