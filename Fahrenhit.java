package Exercice1;
 import java.util.Scanner ;

public class Fahrenhit{
   public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
    System.out.print("Entrer C :");
    double c = sc.nextDouble();
    double F=c* 9/5 +32 ;
    System.out.println("L'aire du cercle est " +F);

}
}
