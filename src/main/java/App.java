public class App {

    public static int addition(int a, int b) {
        return a + b;
    }

    public static int soustraction(int a, int b) {
        return a - b;
    }

    public static void main(String[] args) {
        System.out.println("TP Multibranch Pipeline");
        System.out.println("Branche develop");
        System.out.println("Addition : " + addition(5, 3));
        System.out.println("Soustraction : " + soustraction(5, 3));
    }
}