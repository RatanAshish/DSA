class Solution {
    public int scoreOfParentheses(String s) {
        Stack<Integer> stack= new Stack<>();
        stack.push(0);
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)=='('){
                stack.push(0);
            }
            else {
                int score= stack.pop();
                if(score==0){
                    score=1;
                }
                else{
                    score=score*2;
                }
                int previous= stack.pop();
                stack.push(previous+score);
            }
        }
        return stack.pop();
    }
}