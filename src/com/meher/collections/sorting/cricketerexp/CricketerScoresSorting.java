package com.meher.collections.sorting.cricketerexp;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CricketerScoresSorting {

    public static void main(String[] args) {

        List<Cricketer> cricketers = new ArrayList<>();


        cricketers.add(new Cricketer(1624, "Meher Bonagiri", 196));
        cricketers.add(new Cricketer(17, "Rishabh Pant", 159));
        cricketers.add(new Cricketer(16, "Fin Allen", 256));
        cricketers.add(new Cricketer(27, "Ben Stokes", 252));
        cricketers.add(new Cricketer(45, "Hardik Pandya", 96));

        Cricketer highestScore = cricketers.stream().max(Comparator.comparing(Cricketer::getCricketerScore)).get();
        Cricketer lowestScore = cricketers.stream().min(Comparator.comparing(Cricketer::getCricketerScore)).get();

        System.out.println("*************************************************************************************");
        System.out.println("HighestScore: " +highestScore);
        System.out.println("Lowesrscore: " +lowestScore);

        Cricketer secondHighest = cricketers.stream().sorted(Comparator.comparing(Cricketer::getCricketerScore).reversed()).skip(1).findFirst().get();

        System.out.println("Second Highest: "+secondHighest);

        /* System.out.println("All Cricketers Scores");
        System.out.println("________________________________________________________________________________________");

        for(Cricketer player: cricketers ){

            System.out.println(player);
        }

       System.out.println("________________________________________________________________________________________");

        Cricketer highestScore = cricketers.get(0);
        Cricketer secondHighest = cricketers.get(0);

        for(Cricketer player: cricketers){

            if(player.getCricketerScore() > highestScore.getCricketerScore()){

                secondHighest = highestScore;
                highestScore = player;
            } else if (player.getCricketerScore() > secondHighest.getCricketerScore() && player.getCricketerScore() < highestScore.getCricketerScore()) {

                secondHighest = player;

            }
        }

        System.out.println("________________________________________________________________________________________");

        System.out.println("Highest Sore: "+highestScore);
        System.out.println("Highest Sore: "+secondHighest);*/


    }

}
