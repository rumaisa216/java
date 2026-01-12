import java.util.Scanner;

public class circumference_radius {
    public static void main(String[] args) {
        /*Question:02
        Write a program that takes input of radius of circle and prints its circumference and area*/
        double  PI=3.141;
        System.out.println("Enter radius of your Circle:");
        Scanner sc= new Scanner(System.in);
        double radius=sc.nextDouble();
        double circumference;
        circumference=2*PI*radius;
        System.out.println("The circumference of the circle is: "+ circumference);
        double area;
        area=PI*radius*radius;
        System.out.println("The area of the circle is: "+ area);

        
    }

    
}