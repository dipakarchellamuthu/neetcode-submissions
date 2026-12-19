class Solution {
        public int[] sortArray(int[] nums) {
                mergeSort(nums, 0, nums.length-1);

                        return nums;
                            }
                                public void mergeSort(int[] nums, int left, int right){
                                        if(left<right){
                                                    int mid = (left+right)/2;

                                                                mergeSort(nums, left, mid);
                                                                            mergeSort(nums, mid+1, right);

                                                                                        merge(nums, left, mid, right);
                                                                                                }
                                                                                                    }
                                                                                                        public void merge(int[] nums, int left, int mid, int right){
                                                                                                                int[] arr1 = new int[mid-left+1];
                                                                                                                        int[] arr2 = new int[right-mid];

                                                                                                                                for(int i=0; i<arr1.length; i++)
                                                                                                                                            arr1[i] = nums[left+i];
                                                                                                                                                    for(int i=0; i<arr2.length; i++)
                                                                                                                                                                arr2[i] = nums[mid+i+1];

                                                                                                                                                                        int p1 = 0, p2 = 0, k = left;
                                                                                                                                                                                while(p1<arr1.length && p2<arr2.length){
                                                                                                                                                                                            if(arr1[p1]<arr2[p2])   
                                                                                                                                                                                                            nums[k++] = arr1[p1++];
                                                                                                                                                                                                                        else
                                                                                                                                                                                                                                        nums[k++] = arr2[p2++];
                                                                                                                                                                                                                                                }

                                                                                                                                                                                                                                                        while(p1<arr1.length)
                                                                                                                                                                                                                                                                    nums[k++] = arr1[p1++];
                                                                                                                                                                                                                                                                            while(p2<arr2.length)
                                                                                                                                                                                                                                                                                        nums[k++] = arr2[p2++];
                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                            }
