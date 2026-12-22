class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        HashMap<List<Integer>,List<String>> map = new HashMap<>();

        for(String s : strs){
            List<Integer> l = new ArrayList<>(Collections.nCopies(26,0));
            for(int i=0;i<s.length();i++){
                l.set(s.charAt(i) - 'a', l.get(s.charAt(i)-'a')+1);
            }

            if(map.containsKey(l)){
                //add to the bucket..
                map.get(l).add(s);
            }
            else{
                //create the new map entry and add the string
                List<String> ls = new ArrayList<>();
                ls.add(s);
                map.put(l,ls);
            }
        }

        return new ArrayList<>(map.values());
    }
}
