class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];

        int zeros = 0, nzprod = 1;
        for(int i:nums){
            if(i!=0) nzprod *= i;
            if(i==0) zeros++;
        }

        if(zeros>1) 
            return res;
        for(int i=0; i<n; i++){
            if(zeros==0) 
                res[i] = nzprod/nums[i];
            else if(zeros == 1 && nums[i]==0)
                res[i] = nzprod;
        }
        return res;
    }
}  
