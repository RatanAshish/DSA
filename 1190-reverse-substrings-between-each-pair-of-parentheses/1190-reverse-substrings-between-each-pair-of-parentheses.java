class Solution {
    public String reverseParentheses(String s) {
        Stack<StringBuilder> stack= new Stack<>();
        StringBuilder current= new StringBuilder();
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)=='('){
                stack.push(current);
                current= new StringBuilder();
            } else if(s.charAt(i)==')'){
                current.reverse();

                StringBuilder previous= stack.pop();
                previous.append(current);
                
                current= previous;
            } else {
                current.append(s.charAt(i));
            } 
        } 
        return current.toString();
    }
}