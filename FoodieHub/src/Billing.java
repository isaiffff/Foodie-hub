import java.util.Locale;
public class Billing {
 public static double roundAmount(double a){return Math.round(a*100)/100.0;}
 public static String formatCurrency(double a){return "\u20B9"+String.format(Locale.ENGLISH,"%,.2f",a);}
 public static double calculateDiscount(ShoppingCart c,Customer u){return roundAmount(u.calculateDiscount(c.calculateSubtotal()));}
 public static String couponError(String code,double s){switch(code){case "":return null;case "WELCOME10":return s>=199?null:"Minimum subtotal: ₹199";case "FOODIE50":return s>=399?null:"Minimum subtotal: ₹399";case "SAVE20":return s>=599?null:"Minimum subtotal: ₹599";case "FREEDEL":return s>=299?null:"Minimum subtotal: ₹299";default:return "Unknown coupon code";}}
 public static double couponDiscount(String code,double s,double member){if(couponError(code,s)!=null)return 0;double net=s-member;switch(code){case "WELCOME10":return roundAmount(net*.1);case "FOODIE50":return Math.min(50,net);case "SAVE20":return roundAmount(Math.min(100,net*.2));default:return 0;}}
 public static double delivery(String code,double s){return s==0||s>=499||("FREEDEL".equals(code)&&s>=299)?0:40;}
 public static double total(ShoppingCart c,Customer u,String code){double s=c.calculateSubtotal(),m=calculateDiscount(c,u);return roundAmount(s-m-couponDiscount(code,s,m)+delivery(code,s));}
}
