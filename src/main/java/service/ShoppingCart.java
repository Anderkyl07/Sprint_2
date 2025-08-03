
package service;

import model.Food;
import model.Discountable;
import model.constants.Discount;

public class ShoppingCart  {

    private final Food[] foods;

    public ShoppingCart(Food[] foods) {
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
        double sum = 0.0;
        double sum2 = 0.0;
        for (Food food : foods) {
            if (food.isVegetarian()) {
                sum2 += food.getAmount() * food.getPrice();
            }
            sum += food.getAmount() * food.getPrice();
        }
        sum2 = (sum2 / 100) * Discount.RED_APPLE_DISCOUNT;
        sum += sum2;
        return sum;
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