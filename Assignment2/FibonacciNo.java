import java.util.Scanner;

public class FibonacciNo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a = 1;

        for (int i = 0; i < 500;) {

            System.out.println(+i);
            i = i + a;
            a = i - a;
        }

    }
}
