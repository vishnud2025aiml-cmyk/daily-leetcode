class Solution {
    public boolean isSumEqual(String firstWord, String secondWord, String targetWord) {
        String first="";
        String second="";
        String target="";
        for(int i=0;i<firstWord.length();i++){
            char ch=firstWord.charAt(i);
            int val=(int) (ch-'a');
            first+=String.valueOf(val);
        }
        for(int i=0;i<secondWord.length();i++){
            char ch=secondWord.charAt(i);
            int val=(int) (ch-'a');
            second+=String.valueOf(val);
        }
        for(int i=0;i<targetWord.length();i++){
            char ch=targetWord.charAt(i);
            int val=(int) (ch-'a');
            target+=String.valueOf(val);
        }
        if(Long.parseLong(first)+Long.parseLong(second)==Long.parseLong(target)){
            return true;
        }
        return false;

    }
}