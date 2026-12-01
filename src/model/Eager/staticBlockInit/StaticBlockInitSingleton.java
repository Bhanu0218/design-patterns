package model.Eager.staticBlockInit;

import java.util.HashMap;
import java.util.Map;

public class StaticBlockInitSingleton {

    private static StaticBlockInitSingleton instance;

    static {
        try {
            instance = new StaticBlockInitSingleton();
        } catch (RuntimeException e) {
            e.printStackTrace();
        }
    }

    private final Map<String, Double> map = new HashMap<>();

    private StaticBlockInitSingleton() {
        initHashMap();
    }

    public static StaticBlockInitSingleton getInstance() {
        return instance;
    }

    public void initHashMap() {
        map.put("MacBook", 5000.00);
        map.put("Dell Xps", 5500.00);
        map.put("Lenovo Ideapad", 3000.00);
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
