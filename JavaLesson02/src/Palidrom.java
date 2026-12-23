public class Palidrom {
    public static boolean isPalindrome(String text){
        int left = 0;
        int right = text.length() - 1;

        while (left < right) {
            if (text.charAt(left) == ' ' ){
                left++;
                continue;
            } else if (text.charAt(right) == ' ') {
                right--;
                continue;
            }
            if (text.charAt(left) != text.charAt(right)) {
                return false; // Найдено несовпадение
            }
            left++;
            right--;
        }
        return true; // Все символы совпали
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome("шалаш"));
    }
}
