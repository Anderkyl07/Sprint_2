package model;

import model.constants.Colour;
import model.constants.Discount;

public class Apple extends Food implements Discountable {

    public String colour;

    public Apple(int amount, double price, String colour) {
        super(amount, price, true);
        this.colour = colour;
        if ("red".equals(this.colour)) {
           getDiscount();
        }
        // для других цветов скидка не указана, возвращаем 0
    }

    @Override
    public double getDiscount() {
        if ("red".equals(this.colour)) {
            return Discount.RED_APPLE_DISCOUNT; // 60%
        }
        return 0.0;
    }
}