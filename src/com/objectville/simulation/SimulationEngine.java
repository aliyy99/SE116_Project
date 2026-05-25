package com.objectville.simulation;

import com.objectville.model.*;
import com.objectville.util.*;

import static com.objectville.util.DistanceCalculator.isWithinRange;

public class SimulationEngine {
    private Grid grid;
    private int currentTick;

    public SimulationEngine(Grid grid) {
        this.grid = grid;
        this.currentTick = 1;
    }
    public void runSimulation(int tickCount) {
        for (int i = 0; i < tickCount; i++) {
            System.out.println("Tick " + (currentTick));
            executeTick();
            currentTick++;
        }
    }
        private void executeTick() {
            resetTransientStates();
            executeStep1_Services();
            executeStep2_Utilities();

            if (currentTick > 1) {
                executeStep3_DistributeResources();
            }
            executeStep4and5();
        }

        private void resetTransientStates () {
            for (Cell[] row : grid.getCells()) {
                for (Cell cell : row) {
                    if (cell instanceof Zones) {
                        ((Zones) cell).resetTickData();
                    }
                }
            }
        }
        private void executeStep1_Services () {
            distributeEducation();
            distributeSecurity();
            distributeHealth();
        }
        private void distributeEducation() {
            scanAndApplyService(School.class);
    }
        private void distributeSecurity() {
            scanAndApplyService(PoliceStation.class);
    }
        private void distributeHealth() {
            scanAndApplyService(Hospital.class);
    }

    private void scanAndApplyService(Class<? extends ServiceBuilding> serviceClass) {
        Cell[][] map = grid.getCells();
        int rows = map.length;
        int cols = map[0].length;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (serviceClass.isInstance(map[r][c])) {
                    ServiceBuilding service = (ServiceBuilding) map[r][c];
                    int radius = service.getRadius();
                    String label = service.getServiceType();

                    for (int targetR = 0; targetR < rows; targetR++) {
                        for (int targetC = 0; targetC < cols; targetC++) {
                            Cell targetCell = map[targetR][targetC];

                            if (targetCell instanceof Zones && isWithinRange(r, c, targetR, targetC, radius)) {

                                    Zones zone = (Zones) targetCell;
                                boolean shouldApply = label.equals("security service")
                                        || (zone instanceof House);

                                if (shouldApply) {
                                    applyServiceFlag(zone, label);
                                    System.out.println(zone.getClass().getSimpleName()
                                            + " at (" + targetR + "," + targetC + ") received " + label);
                                }}
                        }
                    }
                }
            }
        }}
        private void applyServiceFlag(Zones zone, String serviceLabel) {
            if (serviceLabel.equals("education service")) zone.setHasEducation(true);
            else if (serviceLabel.equals("security service")) zone.setHasSecurity(true);
            else if (serviceLabel.equals("health service")) zone.setHasHealth(true);
        }


        private void executeStep2_Utilities () {
        for(int r=0;r<grid.getRows();r++){
            for(int c=0;c<grid.getColumns();c++){
                Cell currentCell= grid.getCell(r,c);

                if(currentCell instanceof InternetHub){
                    BFSUtility.distribute_utility(grid,(UtilityProvider) currentCell,"Internet" );
                }
            }
        }
            for(int r=0;r<grid.getRows();r++){
                for(int c=0;c<grid.getColumns();c++){
                    Cell currentCell= grid.getCell(r,c);

                    if (currentCell instanceof WaterStation) {
                        BFSUtility.distribute_utility(grid,(UtilityProvider) currentCell,"Water");
                    }
                }
            }
            for(int r=0;r<grid.getRows();r++){
                for(int c=0;c<grid.getColumns();c++){
                    Cell currentCell= grid.getCell(r,c);

                    if(currentCell instanceof PowerPlant){
                        BFSUtility.distribute_utility(grid,(UtilityProvider) currentCell,"Electricity");
                    }
                }
            }

    }

        private void executeStep3_DistributeResources () {
            ResourcePool.distributeResource(this.grid);
        }

    private void executeStep4and5() {
        for (Cell[] row : grid.getCells()) {
            for (Cell cell : row) {
                if (cell instanceof Zones) {
                    Zones zone = (Zones) cell;
                    int oldLevel = zone.getLevel();

                    zone.update();

                    zone.accumulate();
                    int producedAmount = ((Zones) cell).getOutput();

                    if (zone instanceof House) {
                        System.out.println("House at (" + zone.getRow() + "," + zone.getCol() + ") generated " + producedAmount + " population");
                        ResourcePool.addPopulation(producedAmount);
                    } else if (zone instanceof Industrial) {
                        System.out.println("Industrial at (" + zone.getRow() + "," + zone.getCol() + ") generated " + producedAmount + " goods");
                        ResourcePool.addGoods(producedAmount);
                    } else if (zone instanceof Commercial) {
                        System.out.println("Commercial at (" + zone.getRow() + "," + zone.getCol() + ") generated " + producedAmount + " lifestyle");
                        ResourcePool.addLifestyle(producedAmount);
                    }
                    int newLevel = zone.getLevel();
                    if (newLevel != oldLevel) {
                        String direction = (newLevel > oldLevel) ? "up" : "down";
                        System.out.println(zone.getClass().getSimpleName() + " at (" + zone.getRow() + "," + zone.getCol() + ") levels " + direction + " from " + oldLevel + " to " + newLevel);
                    } }

                }
            }
        }
    }


