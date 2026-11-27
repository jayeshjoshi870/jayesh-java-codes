import java.util.Scanner;
public class p20 {
    public static void main(String[]args){
         Scanner sc = new Scanner(System.in);
         double temp;
         double newtemp;
         String unit;
         System.out.printf("convert celsius to fahrenfiet (C or F): ");
         unit=sc.next().toUpperCase();
         System.out.print("enter the temperature:");
         temp=sc.nextDouble();
        //System.out.printf("the initianl temperature of the boby is :%.2f \n",temp);
        //System.out.printf( "%s",unit);
         newtemp=(unit.equals("c"))? (temp*5/9)+32:(temp-32)*5/9;
         System.out.printf("THE COVERTED TEMPERATURE IS :%.2f°",newtemp);
         sc.close();
    }
}
