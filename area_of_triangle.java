import java.util.Scanner;

public class area_of_triangle {
    public static void main(String[] args) {
        /* Question:08 
        Calculate area of the traingle by using hero's formula.*/
        System.out.println("enter length of the first side of the triangle");
        Scanner sc=new Scanner(System.in);
        double a=sc.nextDouble();
        System.out.println("enter length of the second side of the triangle");
        double b=sc.nextDouble();
        System.out.println("enter length of the third side of the triangle");
        double c=sc.nextDouble();
        double S;
        S=(a+b+c)/2;
        double area;
        area=Math.sqrt(S*(S-a)*(S-b)*(S-c));
        System.out.println("the area of the triangle is:" + area);

    }
    
}