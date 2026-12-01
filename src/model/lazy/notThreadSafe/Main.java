package model.lazy.notThreadSafe;

public class Main {
    static void main() {
        SingletonInventoryLazySingleCheck instance = SingletonInventoryLazySingleCheck.getInstance();

        System.out.println(instance.getPrice("MacBook"));
        System.out.println(instance.getItem("Dell Xps"));
        System.out.println(instance.getInventoryStockSize());
        instance.setItem("Moto Laptop", 2500.00);
        System.out.println(instance.getInventoryStockSize());
    }
}
