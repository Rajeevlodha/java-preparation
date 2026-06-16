package operaters;

import java.util.Scanner;

public class Problem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Original price: ");
        int originalprice = sc.nextInt();
        System.out.println("dicout: ");
        int discout = sc.nextInt();
        int finalPrice = originalprice - discout;
        System.out.println("product original price: "+originalprice);
        System.out.println("after dicount price: "+finalPrice);

    }
}
