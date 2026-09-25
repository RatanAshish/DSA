class Solution {
    //3rd solve this
    public List<String> braceExpansionII(String expression) {
        Set<String> set= solve(expression, 0, expression.length()-1);
        List<String> ans= new ArrayList<>(set);
        Collections.sort(ans);
        return ans;
    }
    //1st solve
    private Set<String> solve(String s, int start, int end){
        Set<String> result= new HashSet<>();
        List<Set<String>> parts= new ArrayList<>();
        int i= start;
        while(i<=end){
            if(s.charAt(i)=='{'){
                int count=1;
                int j= i+1;
                while(count>0){
                    if(s.charAt(j)=='{') {
                count++;
            } 
            else if(s.charAt(j)=='}'){
                count--;
            }
            j++;
          }
          Set<String> inside= solve(s,i+1,j-2);
          parts.add(inside);
          i=j;
        }
        else if(s.charAt(i)==','){
            addProduct(parts,result);
            parts.clear();
            i++;
        }
        else {
            Set<String> single= new HashSet<>();
            single.add(String.valueOf(s.charAt(i)));
            parts.add(single);
            i++;
        }
    }
    addProduct(parts,result);
    return result;
}
// 2nd solve this
private void addProduct(List<Set<String>> parts, Set<String> result){
    Set<String> current= new HashSet<>();
    current.add("");
    for (Set<String> part : parts) {
        Set<String> next = new HashSet<>();
    for(String a: current){
        for(String b: part){
            next.add(a + b);
        }
    }
        current= next;
    }
    result.addAll(current);
  }
}
