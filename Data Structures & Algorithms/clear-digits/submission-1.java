class Solution {
    public String clearDigits(String s) {


        Deque<Character> stack = new ArrayDeque<>();


        for(char c: s.toCharArray()) {

            if(Character.isDigit(c)){
                stack.pop();
            }
            else stack.push(c);
        }

        StringBuilder b = new StringBuilder();

        while(!stack.isEmpty()){
            b.append(stack.pop());
        }
        return b.reverse().toString();
    }
}
