import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello");
        Scanner sc = new Scanner(System.in);
        int age;
        age = sc.nextInt();
        System.out.println("age :"+age);
        double per;
        per = sc.nextInt();
        System.out.println("percent :"+per);
        char grade;
        grade = sc.next().charAt(0);
        System.out.println();
        boolean b;
        b = sc.hasNextBoolean();
        System.out.println("boolean :"+b);
    }
}