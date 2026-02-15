import java.util.Scanner;

public class LaunchEH2 {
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
            System.out.println("Kindly enter size of the array");
            int size = scan.nextInt();
            int ar[] = new int[size];
            System.out.println("Kindly enter element to be inserted in the array");
            int elem = scan.nextInt();
            System.out.println("Kindly enter the position at which element to be added");
            int index = scan.nextInt();
            ar[index] = elem;
            System.out.println("Data inserted in a array is:" + ar[index]);
        }
        catch(ArithmeticException e) {
            System.out.println("Please enter non-zero denominator. Exception Occurred: " + e);
        }
        catch(NegativeArraySizeException e) {
            System.out.println("Array Size cannot be negative. Exception Occurred: " + e);
        }
        catch(ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Out Of Bounds Exception Occurred: " + e);
        }
        catch (Exception e) {
            System.out.println("Some Exception Occurred: " + e);
        }
        System.out.println("Connection Terminated");

    }
}
