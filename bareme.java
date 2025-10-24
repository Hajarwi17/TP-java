package Exercice2;

import java.util.Scanner ;

public class bareme{
   public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
    System.out.print("Entrer la note :");
   double n = sc.nextDouble();

    if(n>=10 && n<12){
        System.out.println("D");}
    
 else if(n>=12 && n<14){
        System.out.println("C");}
    
 else if(n>=14 && n<16){
        System.out.println("B");}
    

 else if(n>=16){
        System.out.println("A");}
    
    else{
       System.out.println("F"); 
    }
   }
}
