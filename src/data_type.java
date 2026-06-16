import java.util.Scanner;

public class data_type {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Student name ");
        String name = sc.nextLine();

        System.out.println("Student age ");
        int age = sc.nextInt();

        System.out.println("student percentage");
        double percentage = sc.nextDouble();

        System.out.println("student Age: " + age);
        System.out.println("student Name: " + name);
        System.out.println("student percentage: " + percentage);

        // Type casting
        int rounded_percentage = (int) percentage;
        System.out.println("rounded percentage: " + rounded_percentage);

    }
}
