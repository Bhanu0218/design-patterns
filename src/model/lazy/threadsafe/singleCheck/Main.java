package model.lazy.threadsafe.singleCheck;

public class Main {
    static void main() {
        SingletonLazyThreadsafeSingleCheck instance = SingletonLazyThreadsafeSingleCheck.getInstance();

        System.out.println(instance.getPrice("MacBook"));
        System.out.println(instance.getItem("Dell Xps"));
        System.out.println(instance.getInventoryStockSize());
        instance.setItem("Moto Laptop", 2500.00);
        System.out.println(instance.getInventoryStockSize());
    }
}
