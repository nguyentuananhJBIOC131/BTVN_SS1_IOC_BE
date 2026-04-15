import java.util.Scanner;
public class Bai3_SS1_IOC_BE {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Phan so 1");
        System.out.print("Tu 1 (a): ");
        int a = scanner.nextInt();
        System.out.print("Mau 1 (b): ");
        int b = scanner.nextInt();

        System.out.println("Phan so 2");
        System.out.print("Tu 2 (c): ");
        int c = scanner.nextInt();
        System.out.print("Mau 2 (d): ");
        int d = scanner.nextInt();

        int tuSo = (a * d) + (b * c);
        int mauSo = b * d;
        System.out.println("\nKết quả: " + tuSo + "/" + mauSo);

        scanner.close();
    }
}
