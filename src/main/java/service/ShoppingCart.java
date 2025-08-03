
package service;

import model.Apple;
import model.Food;
import model.constants.Colour;
import model.constants.Discount;

import java.util.Dictionary;

public class ShoppingCart {

    private Food[] foods;

    public ShoppingCart(Food[] foods) {
        super();
        this.foods = foods;
    }

    //Общая сумма без скидки
    public double getTotalPrice() {
        double sum = 0.0;
        for (Food food : foods) {
            sum += food.getAmount() * food.getPrice();
        }

        return sum;
    }

    // Общая сумма со скидками
    public double getTotalPriceWithDiscounts() {
        double total = 0.0;
        for (Food food : foods) {
            double sum = food.getAmount() * food.getPrice();
            if (food instanceof Apple) {
                Apple apple = (Apple) food;
                if (apple.getColor().equals(Colour.RED)) {
                    sum = (sum / 100) * Discount.RED_APPLE_DISCOUNT;
                } total = total + sum;
            } else {
                total = total + sum;
            }
        }
        return total;
    }

        //Общая сумма всех вегетарианских продуктов без скидки
        public double getTotalVegetarianPrice() {
            double sum = 0.0;
            for (Food food : foods) {
                if (food.isVegetarian()) {
                    sum += food.getAmount() * food.getPrice();
                }
            }
            return sum;
        }
    }

