
package Exercice2;

import java.util.Scanner ;

public class bissextile{
   public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
    System.out.print("Entrer l'annee :");
    int a = sc.nextInt();

    if((a%4==0 && a%100!=0 ) || (a%400 ==0)){
        System.out.println("l'annee est bissextile :");
    }
    else{
        System.out.println("l'annee n'est pas bissextile :");
    }
}
}
