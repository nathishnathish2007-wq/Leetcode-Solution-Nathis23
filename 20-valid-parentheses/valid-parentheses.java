class Solution {
    public boolean isValid(String ss) {
        int n=ss.length();
        Stack<Character>s=new Stack<>();
        HashMap<Character,Character>map=new HashMap<>();
        map.put(']','[');
        map.put('}','{');
        map.put(')','(');

        for(char ch:ss.toCharArray()){
            if(map.containsValue(ch)){
                s.push(ch);
            }
            else if(map.containsKey(ch)){
                if(s.isEmpty()||s.pop()!=map.get(ch))return false;
            }
        }return s.isEmpty();
    }}