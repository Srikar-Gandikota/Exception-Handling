import java.util.Scanner;
class InvalidCustomerException extends Exception{

}
class Atm{
    private int acc=4545;
    private int pw=1234;
    int accountNo;
    int password;
    public void input() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Kindly enter your account number:");
        accountNo = sc.nextInt();
        System.out.println("Kindly enter your password:");
        password = sc.nextInt();
    }
    public void verify() throws InvalidCustomerException {
        if(acc==accountNo&&pw==password){
            System.out.println("Proceed to withdraw cash");
        }
        else{
            throw new InvalidCustomerException();
        }
        }

}
class Bank {
    public void initiate() {
        Atm atm = new Atm();
        try {
            atm.input();
            atm.verify();
        } catch (InvalidCustomerException ice) {
            System.out.println(ice);
        }
    }
}

public class LaunchEH10 {
    public static void main(String[] args) {
        Bank b=new Bank();
        b.initiate();
    }
}
