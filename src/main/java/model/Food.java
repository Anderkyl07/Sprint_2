package model;

public abstract class Food {
    protected int amount;
    protected double price;
    protected boolean isVegetarian;

    public Food(int amount, double price, boolean isVegetarian) { // конструктор для продуктов
        this.amount = amount;
        this.price = price;
        this.isVegetarian = isVegetarian;
    }

    public Food() {

    }

    public int getAmount() { // количество
        return amount;
    }

    public double getPrice() { // цена
        return price;
    }

    public boolean isVegetarian() { //веган или нет
        return isVegetarian;
    }

}