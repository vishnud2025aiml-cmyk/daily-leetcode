class Solution {
    public String resultingString(String s) {
        Stack<Character> stack=new Stack<>();
        for(int i=0;i<s.length();i++){
            int ch=s.charAt(i)-'a'+1;
            if(!stack.isEmpty() && ((ch==1 && stack.peek()-'a'+1==26) || (ch==26 && stack.peek()-'a'+1==1) || (ch==stack.peek()-'a'+1+1 || ch==stack.peek()-'a'+1-1))){
                stack.pop();
            }
            else{
                stack.push(s.charAt(i));
            }
        }
        StringBuilder res=new StringBuilder();

        for(char ch:stack){
            res.append(ch);
        }
        return res.toString();

    }
}