class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>>map=new HashMap<>();
        for(String words:strs){
            char[] ch=words.toCharArray();
            Arrays.sort(ch);
            String nwords=new String(ch);
            if(!map.containsKey(nwords)){
                map.put(nwords,new ArrayList<>());
            }
            map.get(nwords).add(words);

        }return new ArrayList<>(map.values());
    }
}