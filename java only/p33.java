import java.util.Scanner;
public class p33 {
    public static void main(String[]args){
        Scanner sc =  new Scanner(System.in);
        String name = "jayesh" ;
        int age = 20; 
        happy(name ,age);    
        sc.close();
    }
     static void happy(String name ,int age){
        System.out.printf("happy birthday to you %s, your age is %d\n",name,age);
        System.out.printf("happy year bro!/\n");
    }
}
