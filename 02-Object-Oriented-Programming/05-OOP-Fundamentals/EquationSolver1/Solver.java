import java.sql.SQLOutput;
import java.util.Scanner;
public class Solver {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your a(Ax+b): ");
        double a = input.nextDouble();
        System.out.println("Enter your b(ax+B): ");
        double b = input.nextDouble();

        Eq1.Equalation01(a,b);
    }

}