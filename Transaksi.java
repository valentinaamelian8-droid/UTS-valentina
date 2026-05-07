import java.util.ArrayList;

public class Transaksi {
    private ArrayList<Barang> daftar = new ArrayList<>();
    private ArrayList<Integer> jumlah = new ArrayList<>();

    private Diskon diskon = new Diskon();
    private Pajak pajak = new Pajak();

    public void beliBarang(Barang b, int j) {
        daftar.add(b);
        jumlah.add(j);
        b.setStok(b.getStok() - j);
    }

    public void tampilkanTransaksi() {
        System.out.println("\n=== TRANSAKSI ===");
        for (int i = 0; i < daftar.size(); i++) {
            Barang b = daftar.get(i);
            int j = jumlah.get(i);
            System.out.println(b.getNama() + " x" + j + " = " + b.hitungTotal(j));
        }
    }

    public double hitungSubtotal() {
        double total = 0;
        for (int i = 0; i < daftar.size(); i++) {
            total += daftar.get(i).hitungTotal(jumlah.get(i));
        }
        return total;
    }

    public void bayar() {
        double sub = hitungSubtotal();
        double d = diskon.hitungDiskon(sub);
        double p = pajak.hitungPajak(sub);
        double total = sub - d + p;

        tampilkanTransaksi();
        System.out.println("---------------------");
        System.out.println("Subtotal : " + sub);
        System.out.println("Diskon   : " + d);
        System.out.println("Pajak    : " + p);
        System.out.println("Total    : " + total);
    }
}