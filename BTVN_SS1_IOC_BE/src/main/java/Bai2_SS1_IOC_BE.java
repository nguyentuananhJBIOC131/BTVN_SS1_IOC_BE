import java.util.Scanner;
public class Bai2_SS1_IOC_BE {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.print("FirstNumber: ");
            int firstNumber = scanner.nextInt();

            System.out.print("SecondNumber: ");
            int secondNumber = scanner.nextInt();

            int tong = firstNumber + secondNumber;
            int hieu = firstNumber - secondNumber;
            int tich = firstNumber * secondNumber;
            int thuong = firstNumber / secondNumber;
            int phanDu = firstNumber % secondNumber;

            System.out.println("\n--- Ket qua ---");
            System.out.println("firstNumber = " + firstNumber);
            System.out.println("secondNumber = " + secondNumber);
            System.out.println("Tong = " + tong);
            System.out.println("Hieu = " + hieu);
            System.out.println("Tich = " + tich);
            System.out.println("Thuong = " + thuong);
            System.out.println("Phan du = " + phanDu);

            scanner.close();
        }
}