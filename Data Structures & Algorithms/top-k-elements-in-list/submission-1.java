class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i:nums)
            map.put(i, map.getOrDefault(i, 0)+1);

        int n = map.size();
        int[] arr = new int[n];
        int p = 0;
        int base = 2001, offset = 1000;
        for(int i:map.keySet())
            arr[p++] = (i+offset)*base+(map.get(i)+offset);

        for(int i=n/2-1; i>=0; i--)
            heapify(arr, n, i, base, offset);
        
        for(int i=n-1,cnt=0; cnt<k; i--,cnt++){
            int temp = arr[i];
            arr[i] = arr[0];
            arr[0] = temp;

            heapify(arr, i, 0, base, offset);
        }

        int[] res = new int[k];
        for(int i=0; i<k; i++)
            res[i] = arr[n-i-1]/base-offset;

        return res;
        
    }
    public void heapify(int[] arr, int n, int i, int base, int offset){
        int largest = i;
        int left = 2*i+1;
        int right = 2*i+2;

        if(left<n && arr[left]%base-offset>arr[largest]%base-offset)
            largest = left;
        if(right<n && arr[right]%base-offset>arr[largest]%base-offset)
            largest = right;

        if(largest != i){
            int temp = arr[largest];
            arr[largest] = arr[i];
            arr[i] = temp;

            heapify(arr, n, largest, base, offset);
        }
    }
}
