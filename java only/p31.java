import java.util.Scanner;
public class p31 {
    
    public static void main(String[]args) throws InterruptedException
    {
        Scanner sc = new Scanner(System.in);
         int i ;
         System.out.printf("enter a number :");
         i =sc.nextInt();  
         for(int j=i;j>0;j--){
            if (j==5){continue;}
            System.out.println(j);
            Thread.sleep(1000);
            if(j==1)
            {
                System.out.printf("happy new year");
            }
         }
         sc.close();
    }
}

