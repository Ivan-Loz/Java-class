public class SyntaxDemo {

    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
 if (i == 8) {
 break;
 }
 if (i % 2 == 0) {
 continue;
 }
 System.out.println(i);
        }
        int b = 5;
        int after = ++b;
        System.out.println(after);  // 6
        System.out.println(b);      // 6

        int decimal = 10;
        int binary = 0b1010;
        int octal = 012;
        int hexadecimal = 0xA;

        System.out.println(decimal);
        System.out.println(binary);
        System.out.println(octal);
        System.out.println(hexadecimal);

        int c = 5;
        int d = 3;
        System.out.println(c & d); // 1
        System.out.println(c | d); // 7
        System.out.println(c ^ d); // 6
        System.out.println(~c); // -6
    }
}