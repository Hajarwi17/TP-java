package Exercice2;

import java.util.Scanner ;

public class Max{
   public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
    System.out.print("Entrer un nombre :");
    int a = sc.nextInt();

System.out.print("Entrer un nombre :");
    int b= sc.nextInt();
    System.out.print("Entrer un nombre :");
    int c = sc.nextInt();


    if(a > b && a>c){
    System.out.println("Le max est " +a);}
    else if(b>a && b>c) {
        System.out.println("Le max est" +b);}

        else{

         System.out.println("Le max est" +c);}
    }


}