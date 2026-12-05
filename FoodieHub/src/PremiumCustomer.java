public class PremiumCustomer extends Customer {
 public PremiumCustomer(String name,String phone,String address){super(name,phone,address);}
 @Override public double getDiscountRate(){return 0.10;}
 @Override public String getCustomerType(){return "Premium";}
 @Override public double calculateDiscount(double amount){return amount*getDiscountRate();}
}
