package PIZZA;

public class PizzaBiasa extends Pizza {

    public PizzaBiasa(String namaPizza, String ukuran, int harga) {
        super(namaPizza, ukuran, harga);
    }

    @Override
    public int hitungHarga() {
        return super.hitungHarga(); // tidak ada perubahan
    }

    @Override
    public void tampilInfo() {
        System.out.print("[Pizza Biasa] ");
        super.tampilInfo();
    }

    @Override
    public String getTipePizza() {
        return "Pizza Biasa";
    }
}