//Take name as input and print a greeting message for that particular name.
import java.util.Scanner;

public class greeting {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("enter name");
        String name=in.nextLine();
        System.out.println("hello "+name+" gd mrg");
    }
}
