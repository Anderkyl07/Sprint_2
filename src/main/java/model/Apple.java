package model;

import model.constants.Colour;
import model.constants.Discount;

public class Apple extends Food implements Discountable {

    public String colour;

    public Apple(int amount, double price, String colour) {
        super(amount, price, true);
        this.colour = colour;
        if (Colour.RED.equals(getColor())) {
          getDiscount();
        }
    }

    public Apple() {
        super();
    }

    @Override
    public double getDiscount() {
        if (Colour.RED.equals(getColor())) {
            return Discount.RED_APPLE_DISCOUNT; // 60%
        }else{
            return 0.0;
        }
    }


    public String getColor() {
        return colour;
    }
}