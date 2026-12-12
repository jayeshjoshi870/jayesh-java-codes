import java.util.Scanner;
public class p25{
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        String name;
        System.out.print("enter the name:");
        name=sc.nextLine();
        if(name.length() < 4 || name.length() > 12){
            System.out.print("your name should be greater than 4 and less than 12.");
        }else if(name.contains(" ")||name.contains("_")){
         System.out.print("Your name should not contains any spaces or underscore.");
        }
        else{
            System.out.print("your name is valid and your name is: " + name);
        }
        sc.close();
    }
}