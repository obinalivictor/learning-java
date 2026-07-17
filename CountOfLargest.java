import java.util.Scanner;
   public class CountOfLargest{
   public static void main(String [] args){
   
      Scanner input = new Scanner (System.in);
      int largestcount = 0;
      int largest = 0;
      System.out.println("enter number");
         int number = input.nextInt();
   
   while(number != 0){
   
   System.out.println("enter number");
   number = input.nextInt();
   
   if(number > largest){
   largest = number;
   largestcount++;}
   
   }
   
   System.out.println("the largest number: "+largest);
   System.out.println("largest occurs: "+largestcount+" times");
   
   }
   }
