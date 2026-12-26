class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];

        int prod = 1;
        int zeros = 0, nzprod = 1;
        for(int i:nums){
            prod *= i;
            if(i!=0) nzprod *= i;
            if(i==0) zeros++;
        }
        for(int i=0; i<n; i++){
            if(nums[i]!=0) 
                res[i] = prod/nums[i];
            else if(zeros == 1)
                res[i] = nzprod;
            else 
                res[i] = 0;
        }
        return res;
    }
}  
