import java.util.Scanner;

public class Runner {
    public static void main(String[] args) {

        // Tell the user to enter a question
        Scanner scan = new Scanner(System.in);
        System.out.println("Welcome to the Magic 8 Ball!");
        System.out.print("Enter a yes-no question and I will answer it: ");
        String question = scan.nextLine();

        if (question.equals("yes")) {
            int Number = (int) (Math.random() * 3) + 1;
            if (Number == 1) {
                System.out.println("yes!");
            }
            if (Number == 2) {
                System.out.println("Definitely!");
            }
            if (Number == 3) {
                System.out.println("Of Course");
            }

        } else if (question.equals("no")) {
            int Number2 = (int) (Math.random() * 3) + 1;
            if (Number2 == 1) {
                System.out.println("No!");
            }
            if (Number2 == 2) {
                System.out.println("Definitely not!");
            }
            if (Number2 == 3) {
                System.out.println("Hell no");            
            }

        } else {
            System.out.println("EH");  
            System.out.println("MAYBE");  
            System.out.println("prolly");  
        }

        scan.close();
    }
}