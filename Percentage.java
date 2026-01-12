import java.util.Scanner;
public class Percentage {
    public static void main(String[] args) {

        /*Question:01 
        Write a program that prints the percentage marks of high school graduates by taking input
of sum of their obtained marks and Maximum marks.*/

        System.out.println("Enter your obtained marks:");
        Scanner sc=new Scanner(System.in);
        double om= sc.nextDouble();
        System.out.println("Enter Maximum marks");
        double  mm= sc.nextDouble();
        double percent;
        percent=1.0 *om/mm*100;
        System.out.println("Your percentage is: "+percent);
        
    }
    
}