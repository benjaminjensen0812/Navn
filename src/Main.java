import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Dit navn?");
        String name = input.nextLine();
        System.out.println("Dit navn er " + name);
    }
}