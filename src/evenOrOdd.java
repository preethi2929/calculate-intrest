//Write a program to print whether a number is even or odd, also take input from the user.
import java.util.Scanner;
public class evenOrOdd {
    public static void main(String[] args) {
        System.out.println("enter num");
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        if(n%2==0){
            System.out.println("even");
        }
        else
            System.out.println("odd");

    }
}
