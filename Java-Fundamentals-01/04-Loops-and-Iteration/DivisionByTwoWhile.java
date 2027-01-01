import java.util.Scanner;

public class Main {
    public static void  main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Please Enter Your Number");
        float n = input.nextFloat();
        while (n>1){
            n = n/2;
            System.out.print(n+"-)");
        }
    }
}