class Solution {
    public boolean isValid(String s) {
        Map<Character, Character> bracketsMapping = Map.of(
           ')','(',
           '}', '{',
            ']', '['
            );

        char[] chars = s.toCharArray();
        Deque<Character> stack = new ArrayDeque<>();

        for(char c: chars){
            if (bracketsMapping.keySet().contains(c)){
                if (stack.isEmpty()) {
                    return false;
                }
                char closingChar = stack.pop();
                if (bracketsMapping.get(c) != closingChar){
                    return false;
                }
            } else {
                stack.push(c);
            }
        }
    
        return stack.isEmpty();
    }
}