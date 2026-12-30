class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        HashMap<Character,Character> map = new HashMap<>();
        map.put('(',')');
        map.put('[',']');
        map.put('{','}');

        HashSet<Character> set = new HashSet<>();
        set.add('(');
        set.add('[');
        set.add('{');

        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(set.contains(c)){
                //this is an opening bracket add it to the stack.
                stack.push(c);

            }
            else{
                //its a closing bracket, check if it matches the one at the top of the stack
                if(stack.isEmpty()) return false;
                if(map.get(stack.peek())!= c) return false;
                else{
                    stack.pop();
                }

            }

        }
        if(stack.isEmpty()) return true;
        else{
            return false;
        }
    }
}
