import java.util.Scanner;
import java.util.Random;

public class math_class
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();


        //System.out.println(Math.PI);

        //double results;

        //results = Math.pow(2, 3);
        //results = Math.abs(-5);
        //results = Math.sqrt(9); // Brücke
        //results = Math.round(3.24); // 3
        //results = Math.ceil(3.14); // 4
        //results = Math.floor(3.99); // runter immer runter als = 4
        //results = Math.max(10, 20); // biggest Number
        //results = Math.min(10, 20); // lowest Number

        // System.out.println(results);

        // -> HYPOTENUSE c = Math.sqrt(a2 + b2)

        //double a;
        //double b;
        //double c;

        //System.out.print("Enter the length of Side A: ");
        //a = scanner.nextDouble();

        //System.out.print("Enter the length of Side B: ");
        //b = scanner.nextDouble();

        //c = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));

        //System.out.println(c);


        // -> circumference = 2 * Math.PI * radius
        // -> area = Math.PI * Math.pow(radius, 2)
        // -> volume = (4.0 / 3.0) * Math.PI * Math.pow(radius, 3)

        double radius;
        double circumference;
        double area;
        double volume;

        System.out.print("Enter the radius: ");
        radius = scanner.nextDouble();

        circumference = 2 * Math.PI * radius;
        area = Math.PI * Math.pow(radius, 2);
        volume = (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);

        System.out.printf("The circumference is: %.2fcm\n", circumference);
        System.out.printf("The area is: %.1fcm2\n", area);
        System.out.printf("The volume: %.1fcm3\n", volume);

        //  -->>   %.2fcm

        scanner.close();
    }
}
