package kuncijawaban.latihan2;

public class Latihan2Demo {
    public static void main(String[] args) {
        PenomoranAntrean p = PenomoranAntrean.getInstance();
        String n1 = p.ambilNomor("UMUM");
        String n2 = p.ambilNomor("UMUM");
        String n3 = p.ambilNomor("GIGI");
        System.out.println("UMUM: " + n1 + ", " + n2);
        System.out.println("GIGI: " + n3);
    }
}
