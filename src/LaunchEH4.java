import java.util.Scanner;

class Alpha{
    public void  calc()throws ArithmeticException{//duck the exception
        System.out.println("Alpha Connection Established");

            Scanner scan = new Scanner(System.in);
            System.out.println("Kindly Enter the Numerator for Division");
            int n = scan.nextInt();
            System.out.println("Kindly Enter the Denominator for Division");
            int d = scan.nextInt();
            int res = n / d;
            System.out.println("Result of Division is: " + res);


            System.out.println("Please enter the non-zero denominator ");

        System.out.println("Connection Terminated");

    }
}

public class LaunchEH4 {
    public static void main(String[] args) {
        try {
            System.out.println("LaunchEH4 Connection Established");
            Alpha a = new Alpha();
            a.calc();
        }
        catch(ArithmeticException e){
            System.out.println("Exception caught in main");
        }
        System.out.println("LaunchEH4 Connection Terminated");

    }
}
