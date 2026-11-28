class Solution {
    public int largestAltitude(int[] gain) {
        int max=0;
        int prev=0;
        for(int ele:gain){
            prev=prev+ele;
            
            max=(max<prev)?prev:max;
        }
        return max;
    }
}