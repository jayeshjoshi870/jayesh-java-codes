import java.util.Scanner;
public class p23 {
    public static void main(String[]args){

        Scanner sc = new Scanner(System.in);
        double num1,num2,result=0;
        char operator;

        System.out.print("enter the first number:");
        num1=sc.nextDouble();
        System.out.print("enter the second number:");
        num2=sc.nextDouble();
        System.out.print("enter the operator (+,-,*,/,^):");
        operator=sc.next().charAt(0);
        
        switch(operator){
            case '+'-> result=num1+num2;
            case '-'-> result=num1-num2;
            case '*'-> result=num1*num2;
            case '/'-> {
                if(num2==0){
                    System.out.print("enter correct number and zero are not allow in num2");
                }else{
                    result=num1/num2;
                }
            }
            case '^'-> Math.pow(num1,num2);
            default->
            System.out.print("enter the correct operator");
        }
        System.out.printf("num1:%,.2f\n",num1);
        System.out.printf("num2:%,.2f\n",num2);
        System.out.printf("answer:%,.2f\n", result);
        sc.close();
    }
}
