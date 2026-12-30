import java.util.Scanner;
public class p32 {
    public static void main(String[]args)throws InterruptedException{
    Scanner sc = new  Scanner(System.in);
    int rows,columns;
    char symbols;
    System.out.printf("enter the number of rows:");
    rows =sc.nextInt();
    System.out.printf("enter the number of columns:");
    columns = sc.nextInt();
    System.out.printf("enter the number of symbols:");
    symbols = sc.next().charAt(0);
    for (int i = 0;i<rows;i++){
        System.out.printf("%d",rows);
    for(int j = 0; j<columns;j++){
        System.out.printf("%c",symbols);
    } 
   System.out.println();
}for (int k =0;k<columns;k++){
    System.out.printf("%d",columns);
}
    sc.close();
    }
}
