
package edu.zuj.oop3;
import java.util.Scanner;


public class example2 {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("read number and enter last 3 numbers");
        int last =input.nextInt();
        int sumood=0;
        int sumeven=0;
        int sumprime=0;
        
        
       
        for(int i=1;i<=last;i++){
            if (i%2!=0){
                sumood+=i;
                 
            }
            if(i%2!=0){
                sumeven=i;
            } 
            boolean prime=true;
            if(i<2){
                prime=false;
                break;
            }if(prime){
             sumprime+=i;
         }
            
                
        } 
         double avg=(sumprime+sumood)/2;
        System.out.println("sum of ood numbers="+sumood);
        System.out.println("sum of even numbers="+sumeven);
        System.out.println("sum of prime numbers="+sumprime);
         System.out.println(" AVG="+ avg);
        
    }
     
    
}
