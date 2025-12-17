import java.util.Scanner;
import java.util.*;

public class java_first_demo 
{
    public static void main(String[] args)
     {
        Scanner sc =new Scanner(System.in);

        System.out.println("enter the total number of integers you want to evaluate ");
        int num = sc.nextInt();
    
        int summation =0;

        int arr[]=new int[num];



       //Accepting Inputs
        System.out.println("enter the integers :");
        for(int i=0;i<num;i++)
        {
            arr[i]=sc.nextInt();
        
        }
       int largest =arr[0];
        int smallest =arr[0];

        //finding out the largest number
        for(int i=0;i<num;i++)
        {
             if(arr[i]>largest)
             {
                 largest=arr[i];
             }
        }
                         System.out.println("largest="+largest);


         //finding out the smallest number
        for(int i=0;i<=num-1;i++)
        {
             if(arr[i]<smallest)
             {
                 smallest=arr[i];

             }
        }
    System.out.println("smallest="+smallest);


        summation=largest+smallest;
        System.out.println("the summation of largest and smallest="+summation);
    }
    
}
