class Solution {
    public String greatestLetter(String s) {
        Set<Character> set=new HashSet<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch>='a' && ch<='z'){
                set.add(ch);
            }
        }

        boolean check=false;
        char res='A';

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch>='A' && ch<='Z' && set.contains((char) (ch+32))){
                check=true;
                if(ch>res){
                    res=ch;
                }
            }
        }
        if(check){
            return String.valueOf(res);
        }
        return "";
    }
}