class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        HashMap<Character,Integer> str=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            str.put(ch,str.getOrDefault(ch,0)+1);
        }
        for(int i=0;i<t.length();i++){
            char ch=t.charAt(i);
            if(!str.containsKey(ch)||str.get(ch)==0){
                return false;
            }
            str.put(ch,str.get(ch)-1);
        }
        return true;
    }
}