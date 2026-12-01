public class Lejon extends Djur {

    public Lejon(String namn, double vikt) {
        super(namn, vikt);
    }

    @Override
    public String ljud() {
        return "ROAR!";
    }
}