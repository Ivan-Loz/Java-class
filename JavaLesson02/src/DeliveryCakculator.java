public class DeliveryCakculator {
    public static void main(String[] args) {
        double OrderTotal = 3000;
        boolean pickup = false;
        int zone = 1;
        if (OrderTotal <= 0 ){
            System.out.println("Некорректная сумма");
        }
        if (pickup){
            System.out.println("Стоймость: " + OrderTotal +" без самовывоза, "+"зона: нету");
        }
        else {
            switch (zone) {
                case 1:
                    if (OrderTotal >=3000){
                        System.out.println("Стоймость: " + OrderTotal +" без самовывоза, "+"зона: "+ zone +" +0р");
                    }
                    else {
                        System.out.println("Стоймость: " + OrderTotal +" без самовывоза, "+"зона: "+ zone +" +200р");
                    }
                    break;
                case 2:
                    if (OrderTotal >=3000){
                        System.out.println("Стоймость: " + OrderTotal +" без самовывоза, "+"зона: "+ zone +" +0р");
                    }
                    else {
                        System.out.println("Стоймость: " + OrderTotal +" без самовывоза, "+"зона: "+ zone +" +350р");
                    }
                    break;
                default:
                    System.out.println("Стоймость: " + OrderTotal +" без самовывоза, "+"зона: "+ zone +" ошибка");
                    break;
            }
        }



    }
}