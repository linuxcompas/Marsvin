package Marsvin;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MarsvinTestToCSVComma {
    public static void main(String[] args) {
                // 1. ArrayList med historiske begivenheder
                List<MarsvinRace> car = new ArrayList<>();
                car.add(new MarsvinRace( "Fred:Roset:55"));
                car.add(new MarsvinRace("Johnny:Egyptisk:100"));
                car.add(new MarsvinRace("Gilbert:Lava:150"));

                try (FileWriter writer = new FileWriter("marsvin.csv")

                // 3. Print listen (usorteret)
                System.out.println("Original list of pigs:");
                for (MarsvinRace m : MarsvinRace) {
                    System.out.println(m); // toString() bliver kaldt automatisk
                }

                // 4. Sortér listen (Collections.sort kalder compareTo)
                Collections.race(MarsvinRace);

                // 5. Print listen igen – nu er den sorteret efter alfabetet
                System.out.println("\nSorted list of cars alphabetic ):");
                for (MarsvinRace m : MarsvinRace) {
                    System.out.println(m);
                }

            }
}
