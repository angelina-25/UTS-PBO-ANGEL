package PIZZA;

public class Pizza {
    private String namaPizza;
    private String ukuran;
    private int harga;

    public Pizza(String namaPizza, String ukuran, int harga) {
        this.namaPizza = namaPizza;
        this.ukuran = ukuran;
        this.setHarga(harga);
    }

    // Getter
    public String getNamaPizza() { return namaPizza; }
    public String getUkuran() { return ukuran; }
    public int getHarga() { return harga; }

    // Setter
    public void setNamaPizza(String namaPizza) { this.namaPizza = namaPizza; }
    public void setUkuran(String ukuran) { this.ukuran = ukuran; }

    public void setHarga(int harga) {
        if (harga > 0) {
            this.harga = harga;
        } else {
            System.out.println("Harga tidak boleh negatif atau nol!");
            this.harga = 0;
        }
    }

    // Method yang akan dioverride (Polymorphism)
    public int hitungHarga() {
        return harga;
    }

    public void tampilInfo() {
        System.out.println(namaPizza + " (" + ukuran + ") - Rp " + hitungHarga());
    }

    public String getTipePizza() {
        return "Pizza Biasa";
    }
}