class Solution {
    public int removeElement(int[] nums, int val) {
        int start = 0, end = nums.length-1;

        while(start<=end){
            if(nums[start]!=val) start++;
            if(nums[end]==val) end--;

            if(end>=0 && start<=nums.length-1 && nums[start]==val && nums[end]!=val && start<end){
                int temp = nums[start];
                nums[start] = nums[end];
                nums[end] = temp;
                System.out.println("swap:"+Arrays.toString(nums));
            }
        }
        return end+1;
    }
}

// 0 1 2 2 3 0 4 2
// 0 1 3 2 2 0 4 2
// 0 1 3 0 2 2 4 2

// 2,2,3,3
//1