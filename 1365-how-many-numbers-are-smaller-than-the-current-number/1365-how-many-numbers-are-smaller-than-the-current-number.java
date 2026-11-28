class Solution {
    static int max(int[] nums){
        int maxele=-1;
        for(int i=0;i<nums.length;i++){
            maxele=(maxele<nums[i])?nums[i]:maxele;
        }
        return maxele;
    }
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int n=nums.length;
        int len=max(nums);
        int count[]=new int[len+1];
        int res[]=new int[n];

        for(int num:nums){
            count[num]++;
        }
        for(int i=1;i<len+1;i++){
            count[i]+=count[i-1];
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                res[i]=0;
            }else{
                res[i]=count[nums[i]-1];
            }
        }
        return res;




        // int res[]=new int[nums.length];
        // for(int i=0;i<nums.length;i++){
        //     int count=0;
        //     for(int e:nums){
        //         if(e<nums[i]){
        //             count++;
        //         }
        //     }
        //     res[i]=count;
        // }
        // return res;
    }
}