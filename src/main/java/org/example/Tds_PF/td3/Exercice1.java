package org.example.Tds_PF.td3;
import java.util.List;
import java.util.ArrayList;

public class Exercice1 {
    //calculer le totaltime sans prendre le 1 er tour
    static Double totaltime(List<Double>laptimes){
        List<Double> laptimes2 = new ArrayList<>(laptimes);
        laptimes2.remove(0);
        double total = 0.0;
        for(Double d: laptimes2){
            total += d;
        }
    
    return total;
    }

    // calculer la moyenne des tours sans prendre le 1 er tour
    static Double moyenne (List<Double>laptimes){
        Double time= totaltime(laptimes);
        List<Double> laptimes2 = new ArrayList<>(laptimes);
        laptimes2.remove(0);
        Double sum=(double) laptimes2.size();
        return time/sum;
    }
    public static void main(String[] args) {
        List<Double> laptimes = List.of(1.0,2.0,3.0,4.0);
        System.out.println(totaltime(laptimes));
    }
}   