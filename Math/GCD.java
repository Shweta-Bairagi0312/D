public class GCD{
    public static int gcdRec(int a, int b){
        if(b==0) return a;

        return gcdRec(b,a%b);
    }
    public static void main(String[]args){
        int res = gcdRec(20,28);
        System.out.println(res);

    }
}