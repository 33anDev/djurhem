public class Hund extends Djur {

    public Hund(String namn, double vikt) {
        super(namn, vikt);
    }

    @Override
    public String ljud() {
        return "woof woof";
    }
}