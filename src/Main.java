public class Main {
    public static void main(String[] args) {
        Microbe m = new Microbe("Bob", "E.coli", 90, 1.0);
        System.out.println(m);
        Microbe d = m.divide();
        System.out.println(m);
        System.out.println(d);
    }
}