import model.Apple;
import model.Food;
import model.Meat;
import model.constants.Colour;
import model.constants.Discount;
import service.ShoppingCart;

public class Main {

    public static void main(String[] args) {

        Meat meat = new Meat(5, 100); // 5 кг по цене 100 руб/кг, не вегетарианское мясо
        Apple redApple = new Apple(10, 50, "red");     // красные яблоки
        Apple greenApple = new Apple(8, 60, "green");  // зеленые яблоки

        Food[] products = {meat, redApple, greenApple};

        ShoppingCart cart = new ShoppingCart(products);

        System.out.println("Общая сумма без скидки: " + cart.getTotalPrice());
        System.out.println("Общая сумма со скидкой: " + cart.getTotalPriceWithDiscounts());
        System.out.println("Сумма всех вегетарианских продуктов: " + cart.getTotalVegetarianPrice());

    }
}