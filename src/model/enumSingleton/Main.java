package model.enumSingleton;

public class Main {
    static void main() {
        System.out.println(EnumSingleton.INSTANCE.getPrice("MacBook"));
        System.out.println(EnumSingleton.INSTANCE.getItem("Dell Xps"));
        System.out.println(EnumSingleton.INSTANCE.getInventoryStockSize());
        EnumSingleton.INSTANCE.setItem("Moto Laptop", 2500.00);
        System.out.println(EnumSingleton.INSTANCE.getInventoryStockSize());
    }
}
