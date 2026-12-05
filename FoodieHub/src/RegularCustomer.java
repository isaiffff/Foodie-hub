public class RegularCustomer extends Customer {
 public RegularCustomer(String name,String phone,String address){super(name,phone,address);}
 @Override public double getDiscountRate(){return 0.05;}
 @Override public String getCustomerType(){return "Regular";}
 @Override public double calculateDiscount(double amount){return amount*getDiscountRate();}
}
