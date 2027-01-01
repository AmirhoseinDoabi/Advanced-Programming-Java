import java.util.Scanner;

public class Main {
    public static void  main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter Your Number Please :) : ");
        int a = input.nextInt();

        String Main = ( a % 2 == 0) ? "Even":"Odd";
        System.out.format("Your Number %d Is: %s",a,Main);

    }
}