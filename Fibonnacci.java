
import java.util.Scanner ;

public class Fibonnacci{
   public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
    System.out.print("Entrer n :");
   int n = sc.nextInt();
int f=0, u=1, c;

    for(int i=1; i<=n ; i++){
         System.out.print(+f);
         c=f+u;
         f=u;
         u=c;

    }

   }
}