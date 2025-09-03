import java.util.*;
public class JavaBasics{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Number:");
        int n = sc.nextInt();
        if(n<2 && n>=0){
            System.out.println("THIS IS ALSO A PRIME NUMBER");
        }
        if(n==2){
            System.out.println("This is already a Prime Number");
        }
        else{
            boolean isPrime = true;
        for(int i=2; i<=Math.sqrt(n); i++){
            if(n % i == 0){
                isPrime = false;
                break;
            }
                
            if(isPrime == true){
                System.out.println("BRAVO, THIS IS PRIME NUMBER.");
            }
            else{
                System.out.println("SORRY! THIS IS NOT A PRIME NUMBER.");
            }
        }
      }
        
    }
}