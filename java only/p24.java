public class p24 {
    public static void main(String[]args){
        double temp =-20;
        boolean isSunny =false;
        if(temp<=30 && temp>=0 && isSunny){
            System.out.println("this weather is good  and sunny day.");
            System.out.println(" weather is sunny");
        }else if(temp<=30 && temp>=0 && !isSunny){
            System.out.println("this weather is good");
            System.out.println("the weather is clouded");
        }else if(temp<0|| isSunny){
        System.out.println(" weather is sunny And Colded");
        }

    }
}
//&& both condition should be true .
//|| atleast one condition should be true.
// ! check if condition is false or not.