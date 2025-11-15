
package edu.zuj.oop3;
import java.util.Scanner;


public class example { 
    public static void main(String[] args) {
        
        Scanner input =new Scanner(System.in);
        int sumood=0;
        System.out.println("enter 10 number");
        for(int i=0; i<10;i++){
        int num=input.nextInt(); 
        if(num%2!=0){
            sumood+=num;
        }
        
        }
        System.out.println("sum of ood numbers="+sumood);
    }}
