package model.lazy.threadsafe.doubleCheck;

import java.util.HashMap;
import java.util.Map;

public class SingletonLazyThreadSafeDoubleCheck {

    private final Map<String, Double> map = new HashMap<>();

    private static volatile SingletonLazyThreadSafeDoubleCheck instance;

    private SingletonLazyThreadSafeDoubleCheck() {
        initHashMap();
    }

    public void initHashMap() {
        map.put("MacBook", 5000.00);
        map.put("Dell Xps", 5500.00);
        map.put("Lenovo Ideapad", 3000.00);
    }

    public static SingletonLazyThreadSafeDoubleCheck getInstance() {
        if(instance == null) {
            synchronized (SingletonLazyThreadSafeDoubleCheck.class) {
                if(instance == null) {
                    instance = new SingletonLazyThreadSafeDoubleCheck();
                }
            }
        }
        return instance;
    }

    public Double getPrice(String item) {
        return map.get(item);
    }

    public void setItem(String item, Double price) {
        map.put(item, price);
    }

    public Map<String, Double> getItem(String key) {
        Map<String, Double> result = new HashMap<>();

        if(map.containsKey(key)) {
            result.put(key, map.get(key));
        }
        return result;
    }

    public Integer getInventoryStockSize() {
        return map.size();
    }

}
