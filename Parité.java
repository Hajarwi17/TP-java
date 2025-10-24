package Exercice2;

import java.util.Scanner ;

public class Parité{
   public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
    System.out.print("Entrer un nombre :");
    int a = sc.nextInt();
    if(a % 2==0){
    System.out.println("Le nomre est pair");}
    else{
        System.out.println("Le nomre est impair");}
    }


}
