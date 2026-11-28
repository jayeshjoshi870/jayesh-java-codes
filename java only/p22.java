import java.util.Scanner;
public class p22 {
    public static void main(String[]args){
    Scanner sc= new Scanner(System.in);
    String day;
    System.out.printf("enter the day:");
    day=sc.nextLine();
    switch(day){
        case "monday","tuesday","wednesday","thursday","friday" 
        ->System.out.printf("this is working day");
        case "satursday","sunday"
        ->System.out.printf("not working day");
        default -> System.out.printf("enter the correct day");
    }
    sc.close();

    }
    
}
