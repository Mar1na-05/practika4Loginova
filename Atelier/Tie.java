package Atelier;

public class Tie extends Clothes implements MenClothing {
    public Tie(Size size, double price, String color) {
        super(size, price, color);
    }

    // Реализация метода для мужчин
    public void dressMan() {
        System.out.println("Галстук: размер " + size + ", цвет " + color + ", цена " + price);
    }
}
