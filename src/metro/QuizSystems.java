package metro;
import java.util.Scanner;

public class QuizSystems {
    int score = 0;

    public void startQuiz() {
        Scanner sc = new Scanner(System.in);

        for (int i = 1; i <= 5; i++) {
            String answer;

            if (i == 1) {
                System.out.println("1. What is a national animal in india?");
                System.out.println("a) dog b) cat  c) tiger d) lion");
                System.out.print("Your answer: ");
                answer = sc.next().toLowerCase();

                switch (answer) {
                    case "a": case "b": case "c": case "d":
                        if (answer.equals("c")) score++; 
                        else System.out.println("Wrong!");
                        break;
                    default: System.out.println("Invalid option");
                }
            }
            else if (i == 2) {
                System.out.println("2. What is 5 + 7?");
                System.out.println("a) 10  b) 11  c) 12  d) 13");
                System.out.print("Your answer: ");
                answer = sc.next().toLowerCase();

                switch (answer) {
                    case "a": case "b": case "c": case "d":
                        if (answer.equals("c")) score++; 
                        else System.out.println("Wrong!");
                        break;
                    default: System.out.println("Invalid option");
                }
            }
            else if (i == 3) {
                System.out.println("3.What is a national bird in india?");
                System.out.println(" a) crow b) dove c) parrot d) peacock");
                System.out.print("Your answer: ");
                answer = sc.next().toLowerCase();

                switch (answer) {
                    case "a": case "b": case "c": case "d":
                        if (answer.equals("d")) score++; 
                        else System.out.println("Wrong!");
                        break;
                    default: System.out.println("Invalid option");
                }
            }
            else if (i == 4) {
                System.out.println("4.What is a captial of india?");
                System.out.println(" a) Delhi b) Mumbai c) chennai d) hydrabad");
                System.out.print("Your answer: ");
                answer = sc.next().toLowerCase();

                switch (answer) {
                    case "a": case "b": case "c": case "d":
                        if (answer.equals("a")) score++; 
                        else System.out.println("Wrong!");
                        break;
                    default: System.out.println("Invalid option");
                }
            }
            else if (i == 5) {
                System.out.println("5.what is 2+3?");
                System.out.println(" a) 4 b) 5 c) 8 d) 9");
                System.out.print("Your answer: ");
                answer = sc.next().toLowerCase();

                switch (answer) {
                    case "a": case "b": case "c": case "d":
                        if (answer.equals("b")) score++; 
                        else System.out.println("Wrong! Correct");
                        break;
                    default: System.out.println("Invalid option");
                }
            }
        }

      
        String result = (score >= 3) ? "PASS" : "FAIL";

        System.out.println("\nYour final score is: " + score + " out of 5");
        System.out.println("You " + result + " the quiz.");

        sc.close();
    }

    public static void main(String[] args) {
        QuizSystems quiz = new QuizSystems();
        quiz.startQuiz();
    }
}