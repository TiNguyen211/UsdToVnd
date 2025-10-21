import java.util.Scanner;

public class app {
    static void main(String[] args) {
        double vnd = 25000;
        double usd ;
        Scanner src = new Scanner(System.in);
        System.out.print("Enter amount in USD: ");
        usd = src.nextDouble();
        double quydoi = usd * vnd;
        System.out.print("Gia tri quy doi " + quydoi);
    }
}
