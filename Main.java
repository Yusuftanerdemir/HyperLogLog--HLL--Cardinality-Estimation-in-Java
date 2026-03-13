public class Main {

    public static void main(String[] args) {
        HyperLogLog hll1 = new HyperLogLog(10);
        HyperLogLog hll2 = new HyperLogLog(10);

        for (int i = 0; i < 5000; i++) hll1.add("veri_A_" + i);
        for (int i = 3000; i < 10000; i++) hll2.add("veri_B_" + i);

        System.out.println("HLL1 Tahmini (Beklenen 5000): " + hll1.count());
        System.out.println("HLL2 Tahmini (Beklenen 7000): " + hll2.count());

        hll1.merge(hll2);
        System.out.println("Birleştirilmiş Tahmin (Beklenen 10000): " + hll1.count());
    }
}
