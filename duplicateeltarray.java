
import java.util.Scanner;

public class duplicateeltarray {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter array size");
        int n=sc.nextInt();
        int []number=new int[n];
        System.out.println("array elements");
        for(int i=0;i<n;i++){
            number[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++)
        {
            for(int k=i+1;k<n;k++)
            {
                if(number[i]==number[k])
                {
                    System.out.println("duplicate is"+number[i]);
                }
            }
        }
    }
}
