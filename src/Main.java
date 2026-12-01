public class Main {

    public static void main(String[] args) {
        Hund rhino = new Hund("Rhino", 12.5);
        Katt lola = new Katt("Lola", 4.2);
        Lejon simba = new Lejon("Simba", 190.0);

        Djur[] djuren = {rhino, lola};

        for (int i = 0; i < djuren.length; i++) {
            visaDjur(djuren[i]);
        }

        visaDjur(simba);

        rhino.setVikt(-3);

        System.out.println("Antal djur på djurhemmet: " + Djur.getAntalDjur());
    }

    public static void visaDjur(Djur djur) {
        System.out.println(djur.getNamn() + " (" + djur.getVikt() + " kg) säger " + djur.ljud());
    }
}