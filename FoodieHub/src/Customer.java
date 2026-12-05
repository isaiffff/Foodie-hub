public abstract class Customer {
 private final String name,phone,address;
 public Customer(String name,String phone,String address){this.name=name;this.phone=phone;this.address=address;}
 public String getName(){return name;} public String getPhone(){return phone;} public String getAddress(){return address;}
 public abstract double getDiscountRate(); public abstract String getCustomerType(); public abstract double calculateDiscount(double amount);
}
