class Solution {
    public int bagOfTokensScore(int[] tokens, int power) {
        Arrays.sort(tokens);
        int l=0;
        int r=tokens.length-1;
        int score=0;
        while(l<=r){
            if(tokens[l]<=power){
                power-=tokens[l];
                score++;
                l++;
            }
            else if(score>=1 && l!=r){
                score--;
                power+=tokens[r];
                r--;
            }
            else{
                break;
            }
        }
        return score;
    }
}