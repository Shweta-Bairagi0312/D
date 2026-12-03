public class LCM{
    public static int gcdRec(int a, int b){
        if(b==0) return a;

        return gcdRec(b,a%b);
    }

    public static int lcm(int a,int b){
        int gcd = gcdRec(a,b);
        return a*b/gcd;
    }
    public static void main(String[]args){
        int res = lcm(2,10);
        System.out.println(res);
       
    }
}