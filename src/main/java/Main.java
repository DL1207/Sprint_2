import model.Apple;
import model.Meat;

public class Main {
    public static void main(String[] args) {
        Meat meat = new Meat(5, 100);
        Apple redApples = new Apple(10, 50, model.constants.Colour.RED);
        Apple greenApples = new Apple(8, 60, model.constants.Colour.GREEN);

        model.Food[] products = {meat, redApples, greenApples};

        service.ShoppingCart cart = new service.ShoppingCart(products);

        System.out.printf("Общая сумма товаров без скидки: " + cart.getTotalPriceWithoutDiscount() +"\n");
        System.out.printf("Общая сумма товаров со скидкой: " + cart.getTotalPriceWithDiscount() +"\n");
        System.out.printf("Сумма вегетарианских продуктов без скидки: " +
                cart.getVegetarianTotalPriceWithoutDiscount() + "\n");
    }
}
