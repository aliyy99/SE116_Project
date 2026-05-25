package com.objectville.util;

import com.objectville.model.Cell;
import com.objectville.model.Commercial;
import com.objectville.model.House;
import com.objectville.model.Industrial;
import com.objectville.simulation.Grid;

public class ResourcePool {
    private static int totalPopulation;
    private static int totalGoods;
    private static int totalLifestyle;



    public  int getTotalPopulation() {
        return totalPopulation;
    }

    public int getTotalGoods() {
        return totalGoods;
    }

    public int getTotalLifestyle() {
        return totalLifestyle;
      }
    public static void addPopulation(int amount){
        totalPopulation = totalPopulation + amount;
    }
    public static void addGoods(int amount){
        totalGoods = totalGoods + amount;
    }
    public static void addLifestyle(int amount){
        totalLifestyle = totalLifestyle + amount;
    }
    public static void reset(){
        totalLifestyle = 0;
        totalGoods = 0;
        totalPopulation = 0;
    }

    public static void distributeResource(Grid grid){
        int industrialCount = 0;
        int commercialCount = 0;
        int housingCount = 0;
        for(Cell[] cell : grid.getCells()){
            for(Cell cell2: cell){
                if(cell2 instanceof House) housingCount++;
                else if(cell2 instanceof Commercial) commercialCount++;
                else if(cell2 instanceof Industrial) industrialCount++;
            }

        }
        int populationPerZone = 0;
        int goodsPerZone = 0;
        int lifestylePerZone = 0;
        if(industrialCount+commercialCount>0){
            populationPerZone = totalPopulation/(industrialCount+commercialCount);
        }
        if(commercialCount>0){
            goodsPerZone = totalGoods/commercialCount;
        }
        if(housingCount>0){
            lifestylePerZone = totalLifestyle/housingCount;
        }
        for(Cell[] cell : grid.getCells()){
            for(Cell cell2 : cell){
                if(cell2 instanceof House){
                    if (lifestylePerZone > 0) {
                        ((House) cell2).setReceivedLifestyle(lifestylePerZone);
                        System.out.println("House at (" + cell2.getRow() + "," + cell2.getCol() + ") received " + lifestylePerZone + " lifestyle");
                    }
                }
                else if(cell2 instanceof Commercial){
                    if (populationPerZone > 0) {
                        ((Commercial) cell2).setReceivedPopulation(populationPerZone);
                        System.out.println("Commercial at (" + cell2.getRow() + "," + cell2.getCol() + ") received " + populationPerZone + " population");
                    }
                    if (goodsPerZone > 0) {
                    ((Commercial) cell2).setReceivedGoods(goodsPerZone);
                    System.out.println("Commercial at ("+cell2.getRow()+","+cell2.getCol()+") received "+goodsPerZone+" goods");
                }}
                else if(cell2 instanceof Industrial){
                    if (populationPerZone > 0) {
                    ((Industrial) cell2).setReceivedPopulation(populationPerZone);
                    System.out.println("Industrial at ("+cell2.getRow()+","+cell2.getCol()+") received "+populationPerZone+" population");
                }}
            }
        }
        reset();
    }

}
