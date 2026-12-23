public class EnumDemo {
 public static void main(String[] args) {
 OrderStatus status = OrderStatus.NEW;
 System.out.println(status);

 status = OrderStatus.PAID;
 System.out.println(status);
 }
}