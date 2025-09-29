package Marsvin;

public class MarsvinRace
public class marsvin implements Compareable<marsvin> {
    private String navn;
    private String race;
    private int foder;

    public MarsvinRace(String navn, String race,double foder) {
        this.navn = navn;
        this.race = navn;
        this.foder = foder;
    }
    public String getNavn() {
        return.navn;
    }
    public String getRace() {
        return.race;
    }
    public double getFoder() {
        return.foder;
    }
    @Override
    public int CompareTo(MarsvinRace o) {
        return Integer.compare(this.navn, o.year);
    }
}