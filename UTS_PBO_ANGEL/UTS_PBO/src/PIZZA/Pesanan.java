package PIZZA;

public class Pesanan {
    private String namaCustomer;
    private Pizza pizza;        // Composition: Pesanan "has-a" Pizza
    private int jumlah;

    public Pesanan(String namaCustomer, Pizza pizza, int jumlah) {
        this.namaCustomer = namaCustomer;
        this.pizza = pizza;
        this.setJumlah(jumlah);
    }

    // Getter
    public String getNamaCustomer() { return namaCustomer; }
    public Pizza getPizza() { return pizza; }
    public int getJumlah() { return jumlah; }

    // Setter
    public void setNamaCustomer(String namaCustomer) { this.namaCustomer = namaCustomer; }

    public void setJumlah(int jumlah) {
        if (jumlah > 0) {
            this.jumlah = jumlah;
        } else {
            System.out.println("Jumlah harus lebih dari 0!");
            this.jumlah = 1;
        }
    }

    // Method baru
    public int hitungTotalHarga() {
        return pizza.hitungHarga() * jumlah;   // Polymorphism terjadi di sini!
    }

    public void tampilInfoPesanan() {
        System.out.println("Customer     : " + namaCustomer);
        System.out.println("Pizza        : " + pizza.getNamaPizza() + " (" + pizza.getTipePizza() + ")");
        System.out.println("Jumlah       : " + jumlah);
        System.out.println("Total Harga  : Rp " + hitungTotalHarga());
        System.out.println("----------------------------------------");
    }
}