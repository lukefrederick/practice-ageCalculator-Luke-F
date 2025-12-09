import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner ageInput = new Scanner(System.in);
        System.out.println("Please enter your age: ");
        int age = ageInput.nextInt();
        int calculateYears = 100 - age;
        System.out.println("You have " + calculateYears + " years till you are 100 years old.");
        ageInput.close();
    }
}