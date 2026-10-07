class Solution {
    private void dfs(String s, int index, int left, int right, int balance, String current, Set<String> result ) {
        //Base Case
        if(index==s.length()) {
            if(left==0 && right==0 && balance==0){
                result.add(current);
            }
            return;
        }
        char ch = s.charAt(index);
        // Remove current '('
        if (ch == '(' && left > 0) {
            dfs(s, index + 1, left - 1, right,
                balance, current, result);
        }
        // Remove current ')'
        if (ch == ')' && right > 0) {
            dfs(s, index + 1, left, right - 1,
                balance, current, result);
        }
        // Keep current character
        if (ch == '(') {
            dfs(s, index + 1, left, right,
                balance + 1, current + ch, result);
        } 
        else if (ch == ')') {
            if (balance > 0) {
                dfs(s, index + 1, left, right,
                    balance - 1, current + ch, result);
            }
        } 
        else {
            dfs(s, index + 1, left, right,
                balance, current + ch, result);
        }
    }
    public List<String> removeInvalidParentheses(String s) {
        int left=0;
        int right=0;
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)=='('){
                left++;
            }
            else if(s.charAt(i)==')') {
                if(left>0){
                    left--;
                }
                else{
                    right++;
                }
            }
        }
        Set<String> result= new HashSet<>();
        dfs(s, 0, left, right, 0, "", result);
        return new ArrayList<>(result);
    }
}
