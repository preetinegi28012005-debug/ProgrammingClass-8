public class StrongNumber {
    
    public static void main(String[] args) {
        int num = 145;  
        int digit = 0;
        int sum = 0;
        int original=num;


        while (num>0) {
            digit=num%10;

            int fact = 1;
            
            for(int i=1; i<=digit; i++){
                fact=fact*i;
            }
            

            sum +=fact;
            num=num/10;
            
        }
        System.out.println("The original number is " + original);
        System.out.println("The Sum of factorial of each digit is " + sum);

        if(sum==original){
            System.out.println("So, Number is Strong Number");
        }
        else{
            System.out.println("So, Number is not a Strong Number");
        }
    }
}


