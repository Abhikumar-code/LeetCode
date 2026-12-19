class Solution {
    public boolean isPrefixString(String s, String[] words) {
    int ind=0;
    for(int i=0; i<words.length ; i++){
        for(int j=0; j<words[i].length() ; j++){
        if(ind>=s.length()){
        return false; 
        }    
        if(s.charAt(ind)==words[i].charAt(j)){
        ind++;
        }
        else{
            return false;
        }
        }
        if(ind==s.length()){
        return true;
        }
    }
    return false;}
    }
  
  
