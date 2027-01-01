import javax.swing.*;
import java.util.Scanner;

public class Main {
    public static void  main(String[] args){
        Scanner inputs = new Scanner(System.in);
        System.out.println("Enter Your First Number:");
        int a = inputs.nextInt();
        System.out.println("Enter Your Second Number:");
        int b = inputs.nextInt();
        System.out.println("Enter Your Third Number:");
        int c = inputs.nextInt();
        int d;
        if (a>b) {
            d = a;
            a = b;
            b = d;
        }
        if (a>c){
            d = a;
            a = c;
            c = d;
        }
        if (b>c) {
            d = b;
            b = c;
            c = d;
        }

        System.out.println("There is Ur Numbers: "+a+" "+b+" "+c);
    }
}