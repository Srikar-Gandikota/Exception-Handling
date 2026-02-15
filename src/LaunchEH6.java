import java.util.Scanner;
class Alpha12 {
    void calc() {
        System.out.println("Alpha12 Connection Established");
            Scanner scan = new Scanner(System.in);
            try {
                System.out.println("Kindly Enter the Numerator for Division");
                int n = scan.nextInt();
                System.out.println("Kindly Enter the Denominator for Division");
                int d = scan.nextInt();
                int res = n / d;
                System.out.println("Result of Division is: " + res);
            }
            catch(ArithmeticException e) {
                System.out.println("Handled in Alpha");
                throw e;
            }
        System.out.println("Alpha12 Connection Terminated");
    }
}
public class LaunchEH6 {
    public static void main(String[] args) {

            System.out.println("LaunchEH6 Connection Established");
            Alpha12 a = new Alpha12();
            a.calc();
            System.out.println("LaunchEH6 Connection Terminated");

        }
    }
