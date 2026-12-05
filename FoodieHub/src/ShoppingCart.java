import java.util.*;
public class ShoppingCart {
 private final Map<FoodItem,Integer> items=new LinkedHashMap<>();
 public void addItem(FoodItem item,int quantity){if(quantity<=0)throw new IllegalArgumentException("Invalid quantity");items.put(item,items.getOrDefault(item,0)+quantity);}
 public void updateQuantity(FoodItem item,int quantity){if(quantity<0)throw new IllegalArgumentException("Invalid quantity");if(quantity==0)items.remove(item);else items.put(item,quantity);}
 public void removeItem(FoodItem item){items.remove(item);} public Map<FoodItem,Integer> getItems(){return Collections.unmodifiableMap(items);}
 public double calculateSubtotal(){double sum=0;for(Map.Entry<FoodItem,Integer> e:items.entrySet())sum+=e.getKey().getPrice()*e.getValue();return sum;}
 public int getTotalQuantity(){return items.values().stream().mapToInt(Integer::intValue).sum();} public boolean isEmpty(){return items.isEmpty();} public void clearCart(){items.clear();}
}
