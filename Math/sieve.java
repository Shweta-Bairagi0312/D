class Solution {
    public ArrayList<Integer> sieve(int n) {
        // code here
        boolean[] isprime = new boolean[n+1];
        Arrays.fill(isprime,true);
        isprime[0] = false;
        isprime[1] = false;
        for(int i = 2; i*i<=n; i++){
            if(isprime[i]==true){
                for(int j = i*i; j<=n; j = j+i){
                    isprime[j] = false;
                }
            }
        }
        ArrayList<Integer>list = new ArrayList<>();
        for(int i = 0; i<isprime.length; i++){
            if(isprime[i]==true){
                list.add(i);
            }
        }
        return list;
    }
}