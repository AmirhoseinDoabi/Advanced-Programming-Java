import java.util.Scanner;

public class Main {
    public static void  main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Please Enter a number");
        int n = input.nextInt();
        String day;
        switch (n){
            case 1:
                day = "Saturday";
                break;
            case 2:
                day = "Sunday";
                break;
            case 3:
                day = "Monday";
                break;
            case 4:
                day = "Thursday";
                break;
            case 5:
                day = "Wednesday";
                break;
            case 6:
                day = "Tuesday";
                break;
            case 7:
                day = "Friday";
                break;
            default:
                day = "Invalid Number";
                break;
        }
        System.out.format("Your Number %d is the of week: %s", n, day);
    }
}