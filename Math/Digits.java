public class Digits{
    public static void printDigits(int n){
        while(n>0){
            int rem = n%10;
            System.out.println(rem+" ");
            n /= 10;
        }
    }
    
    public static void main(String[]args){
        printDigits(1234);
    }
}