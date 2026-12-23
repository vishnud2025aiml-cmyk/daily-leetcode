class Solution {
    public int countPrimes(int n) {
        // using the sieve of sundaram for finding the prime numbers
        int N=(n-2)/2;
        boolean[] marked=new boolean[N+1];
        for(int i=1;i<=N;i++){
            for(int j=1;i+j+2*i*j<=N;j++){
                marked[i+j+2*i*j]=true;
            }
        }
        if(n<=2){
            return 0;
        }
        int count=1;
        for(int i=1;i<=N;i++){
            if(!marked[i]){
                count++;
            }
        }
        return count;
    }
}