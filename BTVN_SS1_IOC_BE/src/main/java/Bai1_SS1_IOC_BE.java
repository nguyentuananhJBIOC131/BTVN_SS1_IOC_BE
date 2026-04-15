import java.util.Scanner;
public class Bai1_SS1_IOC_BE {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Nhap ban kinh: ");
            double radius = scanner.nextDouble();

            double area = Math.PI * radius * radius;

            System.out.printf("Dien tich: %.2f\n", area);

            scanner.close();
        }
}
