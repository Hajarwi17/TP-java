package Exercice1;

    import java.util.Scanner ;

public class Aire {
   public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
    System.out.print("Entrer le rayon :");
    double a = sc.nextDouble();
    System.out.println("L'aire du cercle est " +Math.PI*a*a);

}
}

