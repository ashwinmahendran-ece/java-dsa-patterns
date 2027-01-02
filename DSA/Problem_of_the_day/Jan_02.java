
import java.util.Scanner;

public class Jan_02 {

    public static int secondHighest(String s) {

        int max = -1;
        int secMax = -1;

        for (char ch : s.toCharArray()) {

            if (Character.isDigit(ch)) {

                int num = ch - '0';

                if (num > max) {
                    secMax = max;
                    max = num;
                } 
                else if (num < max && num > secMax) {
                    secMax = num;
                }
            }
        }

        return secMax;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        int result = secondHighest(s);

        System.out.println("Second highest distinct digit: " + result);

        sc.close();
    }
}
