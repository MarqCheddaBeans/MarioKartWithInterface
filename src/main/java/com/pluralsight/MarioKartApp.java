package com.pluralsight;

public class MarioKartApp {

    public static void main(String[] args) {
        //Create Garage to hold Valuables
        Garage myGarage = new Garage();

        //lets create 2 carts (1 standard and 1 jet) and one coin pile
        StandardKart newStandardKart = new StandardKart("Toad Kart" , 100, 0);
        JetKart fastJetKart = new JetKart("FastKartJetStyle", 1000, 10);
        CoinPile theCoinPile = new CoinPile(1500);

        //add all the valuables to the garage (karts and coins)
        myGarage.add(newStandardKart);
        myGarage.add(fastJetKart);
        myGarage.add(theCoinPile);
    }


}
