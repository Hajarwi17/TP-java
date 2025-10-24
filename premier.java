import java.util.Scanner ;

public class premier{
   public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
    System.out.print("Entrer n :");
   int n = sc.nextInt();
boolean p=true;
if(n<=1){

    p= false;
}
else{
    for(int i=2 ; i<n ; i++){
        if(n%i==0){
            p=false;
            break;
        }
    }
}

if(p)
{
    System.out.println("c'est un nombre premier");
}
else{
    System.out.println("c'est pas un nombre premier");
}
   }
}
