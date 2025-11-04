package com.pluralsight;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MarioKartCompareApp {

    public static void main(String[] args) {

        List<Kart> karts = new ArrayList<>();

        //Create and add kart at the same time to the karts list
        karts.add(new JetKart("Blue Falcon",900,8));
        karts.add(new StandardKart("Fear Extractor",1600,12));
        karts.add(new JetKart("Cloud Jumper",750,5));
        karts.add(new StandardKart("Rocky Road",950,9));

        //We have a list of complex things we need to sort but dont know how they need to be sort
        Collections.sort(karts);

        System.out.println("===================List Separator=================");
        for(Kart k : karts){
            System.out.println(k.getName());
        }
        //transactions.sort(Comparator.comparing(Transaction::getDate).thenComparing(Transaction::getTime).reversed());
    }
}