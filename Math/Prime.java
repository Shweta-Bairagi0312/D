public class Prime{
    public static  void isPrime(int n){
        if(n==0||n==1){
            System.out.println("Not Prime");
        }
        for(int i = 2; i*i<=n; i++){
            if(n%i==0){
                System.out.println("Not Prime");
            }
        }
        System.out.println("Prime");

    }
    public static void main(String[]args){
        int num = 10;
        isPrime(num);

    }
}