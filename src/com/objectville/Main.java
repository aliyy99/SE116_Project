package com.objectville;

import com.objectville.model.Cell;
import com.objectville.simulation.Grid;
import com.objectville.simulation.SimulationEngine;
import com.objectville.util.MapParser;

public class Main {
    public static void main(String[] args) {

        if(args.length!=2){
            System.exit(1);
        }
        String mapFile=args[0];
        int ticks;
        try{
            ticks=Integer.parseInt(args[1]);
        }
        catch (NumberFormatException e){
            System.out.println("Tick count must be a positive integer");
            System.exit(1);
            return;
        }
        Cell[][] cells= MapParser.parseMap(mapFile);
        if(cells==null){
            System.out.println("Map file is empty "+mapFile);
            System.exit(1);
            return;
        }
        Grid grid=new Grid(cells);
        SimulationEngine engine=new SimulationEngine(grid);
        engine.runSimulation(ticks);
    }
}
