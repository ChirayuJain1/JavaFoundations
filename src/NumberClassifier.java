import java.util.Scanner;
public class NumberClassifier {
    public static void main(String[] args) {
        System.out.print("Enter an integer: ");
        Scanner input = new Scanner(System.in);

        int num = input.nextInt();

        //Checking if the sign of the number
        if(num > 0){
            System.out.println("Sign: Positive");
        }
        else if(num == 0){
            System.out.println("Sign: Zero");
        }
        else{
            System.out.println("Sign: Negative");
        }

        //Checking Odd or Even
        if(num % 2 == 0){
            System.out.println("Parity: Even");
        }
        else{
            System.out.println("Parity: Odd");
        }

        input.close();

    }
}
