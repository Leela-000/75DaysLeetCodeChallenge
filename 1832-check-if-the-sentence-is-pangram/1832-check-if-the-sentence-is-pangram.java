class Solution {
    public boolean checkIfPangram(String sentence) {
        // boolean res[]=new boolean[26];
        // for(int i=0;i<sentence.length();i++){
        //     char ch=sentence.charAt(i);
        //     res[ch-'a']=true;
        // }
        // for(boolean ele:res){
        //     if(!ele){return false;}

        // }
        // return true;

        for(char ch='a';ch<='z';ch++){
            if(sentence.indexOf(ch)==-1){
                return false;
            }
        }
        return true;
    }
}