import java.util.Scanner;

public class LaunchEH1 {
    public static void main(String[] args) {
        System.out.println("Connection Established");
        try {
            Scanner scan = new Scanner(System.in);
            System.out.println("Kindly Enter the Numerator for Division");
            int n = scan.nextInt();
            System.out.println("Kindly Enter the Denominator for Division");
            int d = scan.nextInt();
            int res = n / d;
            System.out.println("Result of Division is: " + res);
        }
        catch(Exception e){
            System.out.println("Please enter the non-zero denominator ");
        }
        System.out.println("Connection Terminated");
    }
}
