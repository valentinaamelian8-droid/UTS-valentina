public class Barang extends Produk {
    private int stok;

    public Barang(String nama, double harga, int stok) {
        super(nama, harga);
        this.stok = stok;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    @Override
    public double hitungTotal(int jumlah) {
        return getHarga() * jumlah;
    }
}