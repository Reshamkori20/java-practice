
import java.util.Scanner;

public class rectangle{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.print("length =");
    double length = sc.nextDouble();

    System.out.print("width =");
    double width = sc.nextDouble();


    double area = length*width;
    double perimeter = 2 * (length + width);

    System.out.println("area =" + area);
    System.out.println("perimeter =" + perimeter);

    }
    
}
