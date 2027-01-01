import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
    System.out.print("Please Enter Your Number: ");
    int n = input.nextInt();
    if(n%2==0){
        System.out.println("Your Number Is Zoj");
    }
    else {
        System.out.println("Your Number is Fard");
    }
    }
}