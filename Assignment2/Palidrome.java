import java.util.Scanner;

public class Palidrome {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number :");
        int no = sc.nextInt();
        int n = no;
        int rev = 0;

        while (no != 0) {
            int dig = no % 10;
            rev = rev * 10 + dig;
            no = no / 10;
        }
        if (n == rev) {
            System.out.println("Palidrome Number ");
        } else {
            System.out.println("Not Palidrome ");
        }

    }
}
