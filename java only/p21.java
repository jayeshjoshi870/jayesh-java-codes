import java.util.Scanner;
public class p21{
    public static void main(String[]args){
    Scanner sc= new Scanner(System.in);
    String day;
    System.out.printf("enter the day:");
    day=sc.next().toLowerCase();
     
     switch(day){
       
        case "monday"->System.out.printf("first day of the week");
        case "tuesday"->System.out.printf("second day of the week");
        case "wednesday"->System.out.printf("three day of the week");
        case "thursday"->System.out.printf("four day of the week");
        case "friday"->System.out.printf("five day of the week");
        case "satursday"->System.out.printf("sixed day of the week");
        case "sunday"->System.out.printf("last day of the week");
        default->System.out.printf("enter the vailid day");
    }
    sc.close();
    }
}