package Exercice1;
import java.util.Scanner ;

public class BMI{
   public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
    System.out.print("Entrer la masse :");
    double m = sc.nextDouble();
System.out.print("Entrer la taille :");
    double t = sc.nextDouble();
    System.out.println("L'aire du cercle est " + m/(t*t));

}
}