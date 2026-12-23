class Solution {
    public int[] plusOne(int[] digits) {
        int carry=0;
        digits[digits.length-1]+=1;
        for(int i=digits.length-1;i>=0;i--){
            if(digits[i]+carry<10){
                digits[i]+=carry;
                return digits;
            }
            else{
                digits[i]=0;
                carry=1;
            }
        }
        int[] res=new int[digits.length+carry];
        if(carry==1){
            res[0]=1;
            for(int i=1;i<res.length;i++){
                res[i]=digits[i-1];
            }
        }
        return res;
    }
}