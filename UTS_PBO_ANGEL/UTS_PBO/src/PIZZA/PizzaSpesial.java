package PIZZA;

public class PizzaSpesial extends Pizza {
    private int diskonPersen;

    public PizzaSpesial(String namaPizza, String ukuran, int harga, int diskonPersen) {
        super(namaPizza, ukuran, harga);
        this.diskonPersen = (diskonPersen >= 0 && diskonPersen <= 100) ? diskonPersen : 0;
    }

    @Override
    public int hitungHarga() {
        int hargaDasar = super.getHarga();
        int diskon = (hargaDasar * diskonPersen) / 100;
        return hargaDasar - diskon;
    }

    @Override
    public void tampilInfo() {
        System.out.print("[Pizza Spesial - " + diskonPersen + "% OFF] ");
        System.out.println(getNamaPizza() + " (" + getUkuran() + ") - Rp " + hitungHarga());
    }

    @Override
    public String getTipePizza() {
        return "Pizza Spesial";
    }
}