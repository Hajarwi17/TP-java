package Exercice2;

import java.util.Scanner;

public class triangle{
   public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
    System.out.print("Entrer a:");
   int a = sc.nextInt();

System.out.print("Entrer b :");
   int b = sc.nextInt();
   System.out.print("Entrer c :");
  int c = sc.nextInt();






    if(a==b && b==c){
        System.out.println("equilateral");}
    
 else if(a==b  || a==c  || b==c){
        System.out.println("isocel");}
    

    
    else{
       System.out.println("scalene"); 
    }
   }
}