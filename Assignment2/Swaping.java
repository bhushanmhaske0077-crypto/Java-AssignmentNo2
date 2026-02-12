import java.util.Scanner;

public class Swaping {

   public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Two Number :");
        int a = sc.nextInt();
        int b = sc.nextInt();

        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("After Swaping Numer :"+"\n a :" + a +"\nb :" + b);

        sc.close();
    }
}
