import java.util.Scanner;
public class p19{

public static void main(String[]args){
 Scanner sc=new Scanner(System.in);
//int score;
int hours,income;
/*System.out.printf("enter the the number:");
score=sc.nextInt();*/
System.out.printf("enter the the hours:");
hours=sc.nextInt();
System.out.printf("enter your salary:");
income=sc.nextInt();
/*String passOrfail =(score>=60) ? "PASS":"FAIL";
System.out.println(passOrfail);
String evenOrodd =(score % 2== 0)? "EVEN":"ODD";
System.out.println(evenOrodd);*/
String timeOfday=(hours<12)? "PM":"AM";
System.out.println(timeOfday);
Double taxrate=(income>40000.00)? 0.25 : 0.45;
System.out.println(taxrate);
sc.close();
}

}