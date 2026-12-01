public class Katt extends Djur {

    public Katt(String namn, double vikt) {
        super(namn, vikt);
    }

    @Override
    public String ljud() {
        return "Mjauuu!";
    }
}