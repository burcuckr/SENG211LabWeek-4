import java.util.Scanner;
public class DayOfTheWeek {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number between 1 to 7: ");
        int dayNum = scanner.nextInt();
        if (dayNum == 1) {
            System.out.println("Monday");
        } else if (dayNum == 2) {
            System.out.println("Tuesday");
        } else if (dayNum == 3) {
            System.out.println("Wednesday");
        } else if (dayNum == 4){
            System.out.println("Thursday");
        } else if (dayNum == 5){
            System.out.println("Friday");
        }else if (dayNum == 6){
            System.out.println("Saturday");
        }else if (dayNum == 7){
            System.out.println("Sunday");
        }else{
            System.out.println("Invalid input");
        }

    }
}
