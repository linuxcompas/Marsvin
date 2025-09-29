package Marsvin;

public class MarsvinRace {
    public class MarsvinRace implements Comparable<MarsvinTest> {

        private String name;
        private String race;
        private int foder;

        // 1. Constructor – bruges til at oprette en ny historisk begivenhed
        public MarsvinRace ( String name, String race, int foder) {
            this.name = name;
            this.race = race;
            this.foder = foder;
        }

        // 2. Getters (kun til at læse værdier)
        public String getName() {
            return name;
        }
        public String getRace() {
            return race;
        }
        public String getFoder() {
            return foder;

        // 3. compareTo-metoden
        // Teori: Når en klasse implementerer Comparable, kan objekter af den
        // klasse sammenlignes med hinanden. Collections.sort() bruger compareTo().
        // Vi vælger her at sammenligne på årstallet.
        @Override
        public int compareTo(MarsvinRace o) {
            // Stigende sortering (ældste først)
            return this.race.compareTo(o.race);

            // Hvis du vil have det i faldende rækkefølge (nyeste først):
            // return Integer.compare(o.year, this.year);
        }

        // 4. toString-metoden
        // Teori: Når vi printer et objekt, kalder Java automatisk toString().
        // Her definerer vi selv hvordan objektet vises.
        @Override
        public String toString() {
            return name + ": " + race + " : " + foder + "";
        }
