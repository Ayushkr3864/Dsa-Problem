class Solution {
    public boolean checkString(String s) {
       int i=0;
       if(s.length()==1){
        return true;
       }
       while(i<s.length() && s.charAt(i)!='b'  ){
        i++;
       } 
       for(int j=i;j<s.length();j++){
        if(s.charAt(j)=='a'){
            return false;
        }
       }
       return true;
    }
}