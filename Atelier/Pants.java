package Atelier;

public class Pants extends Clothes implements MenClothing, WomenClothing {
    public Pants(Size size, double price, String color) {
        super(size, price, color);
    }

    // Реализация метода для мужчин
    public void dressMan() {
        System.out.println("Мужские штаны: размер " + size + ", цвет " + color + ", цена " + price);
    }

    // Реализация метода для женщин
    public void dressWomen() {
        System.out.println("Женские штаны: размер " + size + ", цвет " + color + ", цена " + price);
    }
}
