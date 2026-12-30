import java.util.Scanner;
public class p29{
    public static void main(String[]args) throws InterruptedException{
        Scanner sc =new Scanner(System.in);
        System.out.printf("enter the number to start countdown:");
        int start = sc.nextInt();
        for(int i=start;i>0;i--){
            System.out.printf("%d \n", i);
            Thread.sleep(1000);
        }System.out.println("happy new year");
        sc.close();
    }
}