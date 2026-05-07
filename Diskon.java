public class Diskon {
    public double hitungDiskon(double subtotal) {
        if (subtotal > 100000) {
            return subtotal * 0.1;
        }
        return 0;
    }
}