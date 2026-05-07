import java.util.Scanner;
import java.util.ArrayList;

class Barang {
    private String nama;
    private double harga;
    private int stok;

    public Barang(String nama, double harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    public void kurangiStok(int jumlah) {
        stok -= jumlah;
    }
}

class Transaksi {
    private ArrayList<Barang> keranjang = new ArrayList<>();
    private ArrayList<Integer> jumlah = new ArrayList<>();

    public void beliBarang(Barang b, int j) {
        keranjang.add(b);
        jumlah.add(j);
        b.kurangiStok(j);
    }

    public void tampilkanTransaksi() {
        if (keranjang.isEmpty()) {
            System.out.println("Belum ada transaksi.");
            return;
        }

        for (int i = 0; i < keranjang.size(); i++) {
            System.out.println(
                keranjang.get(i).getNama() + " x " + jumlah.get(i)
            );
        }
    }

    public double hitungSubtotal() {
        double total = 0;
        for (int i = 0; i < keranjang.size(); i++) {
            total += keranjang.get(i).getHarga() * jumlah.get(i);
        }
        return total;
    }

    public void bayar() {
        System.out.println("Total bayar: " + hitungSubtotal());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Barang> list = new ArrayList<>();
        Transaksi t = new Transaksi();

        int p;
        do {
            System.out.println("\n1.Tambah 2.Tampil 3.Beli 4.Transaksi 5.Total 6.Bayar 7.Keluar");
            System.out.print("Pilih: ");
            p = in.nextInt();

            if (p == 1) {
                in.nextLine();
                System.out.print("Nama: ");
                String n = in.nextLine();
                System.out.print("Harga: ");
                double h = in.nextDouble();
                System.out.print("Stok: ");
                int s = in.nextInt();

                list.add(new Barang(n, h, s));
            } else if (p == 2) {
                System.out.println("\nDaftar Barang:");
                for (int i = 0; i < list.size(); i++) {
                    System.out.println(i + ". " + list.get(i).getNama() + " | Stok: " + list.get(i).getStok());
                }
            } else if (p == 3) {
                if (list.isEmpty()) {
                    System.out.println("Barang kosong!");
                } else {
                    System.out.print("Index barang: ");
                    int i = in.nextInt();
                    System.out.print("Jumlah beli: ");
                    int j = in.nextInt();

                    if (i >= 0 && i < list.size()) {
                        if (j <= list.get(i).getStok()) {
                            t.beliBarang(list.get(i), j);
                        } else {
                            System.out.println("Stok tidak cukup!");
                        }
                    } else {
                        System.out.println("Index tidak valid!");
                    }
                }
            } else if (p == 4) {
                t.tampilkanTransaksi();
            } else if (p == 5) {
                System.out.println("Subtotal: " + t.hitungSubtotal());
            } else if (p == 6) {
                t.bayar();
            }

        } while (p != 7);

        System.out.println("Program selesai");
    }
}