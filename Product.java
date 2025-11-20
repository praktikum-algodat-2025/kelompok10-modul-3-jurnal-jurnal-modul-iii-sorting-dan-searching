public class Product {
    private String namaProduk;
    private int harga;
    private double rating;

    public Product(String namaProduk, int harga, double rating) {
        this.namaProduk = namaProduk;
        this.harga = harga;
        this.rating = rating;
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public int getHarga() {
        return harga;
    }

    public double getRating() {
        return rating;
    }

    @Override
    public String toString() {
        return String.format("- %-30s | Rp %,8d | %.1f", namaProduk, harga, rating);
    }
}