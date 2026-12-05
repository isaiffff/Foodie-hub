import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.Base64;
import java.nio.charset.StandardCharsets;
public class Order {
 public final String id,receipt; public final long created; public final double total;
 public Order(String id,long created,double total,String receipt){this.id=id;this.created=created;this.total=total;this.receipt=receipt;}
 public static Order create(ShoppingCart cart,Customer customer,String coupon,String payment,boolean cutlery){
 long now=System.currentTimeMillis();String id="FH-"+UUID.randomUUID().toString().substring(0,8).toUpperCase(Locale.ROOT);double s=cart.calculateSubtotal(),m=Billing.calculateDiscount(cart,customer),p=Billing.couponDiscount(coupon,s,m),d=Billing.delivery(coupon,s),t=Billing.total(cart,customer,coupon);
 StringBuilder b=new StringBuilder("FOODIEHUB — ORDER RECEIPT\n================================\n");b.append("Order: ").append(id).append("\nDate: ").append(LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy HH:mm"))).append("\nCustomer: ").append(customer.getName()).append("\nPhone: +91 ").append(customer.getPhone()).append("\nAddress: ").append(customer.getAddress()).append("\nType: ").append(customer.getCustomerType()).append("\nCutlery: ").append(cutlery?"Included (free)":"Not included").append("\n--------------------------------\n");
 for(Map.Entry<FoodItem,Integer> e:cart.getItems().entrySet())b.append(e.getKey().getName()).append(" x ").append(e.getValue()).append("  ").append(Billing.formatCurrency(e.getKey().getPrice()*e.getValue())).append("\n");
 b.append("--------------------------------\nSubtotal: ").append(Billing.formatCurrency(s)).append("\nCustomer discount: -").append(Billing.formatCurrency(m)).append("\nCoupon: ").append(coupon.isEmpty()?"None":coupon).append("\nCoupon discount: -").append(Billing.formatCurrency(p)).append("\nDelivery: ").append(Billing.formatCurrency(d)).append("\nTOTAL: ").append(Billing.formatCurrency(t)).append("\nPayment: ").append(payment).append("\nPayment status: ").append(payment.equals("Cash on Delivery")?"Due on delivery (demo)":"Simulated payment successful").append("\nEstimated delivery: 30–40 minutes (demo)\nThank you for choosing FoodieHub!\n");return new Order(id,now,t,b.toString());}
 public int stage(){long minutes=Math.max(0,System.currentTimeMillis()-created)/60000;return minutes>=35?4:minutes>=20?3:minutes>=10?2:minutes>=2?1:0;}
 public String status(){return new String[]{"Confirmed","Preparing","Packed","Out for delivery","Delivered"}[stage()];}
 public String encode(){return id+"\t"+created+"\t"+total+"\t"+Base64.getEncoder().encodeToString(receipt.getBytes(StandardCharsets.UTF_8));}
 public static Order decode(String line){String[] a=line.split("\t",4);return new Order(a[0],Long.parseLong(a[1]),Double.parseDouble(a[2]),new String(Base64.getDecoder().decode(a[3]),StandardCharsets.UTF_8));}
 public String toString(){return id+" | "+Billing.formatCurrency(total)+" | "+status();}
}
