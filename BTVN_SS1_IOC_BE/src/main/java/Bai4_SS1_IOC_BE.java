import java.util.Scanner;
public class Bai4_SS1_IOC_BE {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        float width, height, area, perimeter;

        System.out.print("Width: ");
        width = scanner.nextFloat();

        System.out.print("Height: ");
        height = scanner.nextFloat();

        area = width * height;
        perimeter = 2 * (width + height);

        System.out.printf("Dien tich : %.2f\n", area);
        System.out.printf("Chu vi : %.2f\n", perimeter);

        scanner.close();
    }
}
