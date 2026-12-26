class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
    //     boolean[] isOn= new boolean[101];
    //     for(int b: bulbs){
    //         isOn[b]= !isOn[b];
    //     }
    //     List<Integer> result= new ArrayList<>();
    //     for(int i=1; i<=100; i++){
    //         if(isOn[i]){
    //             result.add(i);
    //         }
    //     }
    //     return result;

    //HashSet Approach
    Set<Integer> onBulbs= new HashSet<>();
    for(int b: bulbs){
        if(onBulbs.contains(b)){
            onBulbs.remove(b); //ON tha -> OFF kar do
        }
        else {
            onBulbs.add(b); //OFF tha-> ON kar do
        }
    }
    List<Integer> result= new ArrayList<>(onBulbs);
    Collections.sort(result);
    return result;
    }
}