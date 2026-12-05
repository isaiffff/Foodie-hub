public class FoodItem {
 private final int id; private final String name,category,imagePath; private final double price;
 public FoodItem(int id,String name,String category,double price,String imagePath){this.id=id;this.name=name;this.category=category;this.price=price;this.imagePath=imagePath;}
 public int getId(){return id;} public String getName(){return name;} public String getCategory(){return category;} public double getPrice(){return price;} public String getImagePath(){return imagePath;}
}
