import java.util.Scanner;

public class ReverseNo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Number :");
        int no = sc.nextInt();

        int rev = 0;

        while (no != 0) {
            int dig = no % 10;
            rev = rev * 10 + dig;
            no = no / 10;

        }
        System.out.println("Reverse No :" + rev);

    }
}
