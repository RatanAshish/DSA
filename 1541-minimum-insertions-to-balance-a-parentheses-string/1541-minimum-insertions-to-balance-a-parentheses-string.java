class Solution {
    public int minInsertions(String s) {
        int open=0;
        int insertions=0;
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)=='('){
                open++;
            }
            else {
                if(i+1 < s.length() && s.charAt(i+1)==')'){
                    if(open==0){
                        insertions++;
                    } else {
                        open--;
                    }
                    i++;
                }
                else {
                    if(open==0){
                        insertions= insertions+2;
                    }
                    else {
                        open--;
                        insertions++;
                    }
                }
            }
        }
        return insertions+2*open;
    }
}