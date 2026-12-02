public abstract class Djur {

    private static int antalDjur = 0;
    private static final double MIN_VIKT = 0;

    private final String namn;
    private double vikt;

    public Djur(String namn, double vikt) {
        this.namn = namn;
        setVikt(vikt);
        antalDjur++;
    }

    // varje djur har sitt eget ljud
    public abstract String ljud();

    public String getNamn() {
        return namn;
    }

    public double getVikt() {
        return vikt;
    }

    public static int getAntalDjur() {
        return antalDjur;
    }

    public void setVikt(double vikt) {
        if (vikt <= MIN_VIKT) {
            System.out.println("Fel: " + vikt + " kg går inte, vikten stoppades. Vikten är fortfarande " + this.vikt + " kg.");
        } else {
            this.vikt = vikt;
        }
    }
}