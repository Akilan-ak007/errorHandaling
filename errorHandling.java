/* //types of error
//input miss match
//arithmetic exception
import java.util.Scanner;

public class errorHandling {
   public static void main(String[] args) {
     Scanner ob = new Scanner(System.in);

     try{
        int age= ob.nextInt();
        if (age<1){
            throw new ArithmeticException("age should be greaer than one");//if there is no error but u want to through an error
         }
      }

     catch(Exception a){
         System.out.println(a);
     }
     finally{
     System.out.println("program ended");
     }
   }
    
} */ 

//custom expection handling
import java.util.Scanner;

class WrongException extends Exception{
    WrongException(String a){
      super(a);
    }
}

public class errorHandling {
   public static void main(String[] args) {
     Scanner ob = new Scanner(System.in);

     try{
        int age= ob.nextInt();
        if (age<18){
              throw new WrongException("your age chould be greater than 18");
         }
      }
     catch (WrongException a){
      System.out.println(a.getMessage());
     }

     catch(Exception a){
         System.out.println(a);
     }
     finally{
      ob.close();
     System.out.println("program ended");
     }
   }}
