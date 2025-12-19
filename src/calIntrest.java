//Write a program to input principal, time, and rate (P, T, R) from the user and find Simple Interest.
import java.util.Scanner;
public class calIntrest {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("enter principal");
        int p=in.nextInt();
        System.out.println("enter rate");
        int R=in.nextInt();
        System.out.println("enter interest");
        int T=in.nextInt();
        int intrest=(p*R*T)/100;
        System.out.println("intrest="+intrest);
    }
}
