class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i:nums)
            map.put(i, map.getOrDefault(i, 0)+1);

        int n = nums.length;
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        for(int i=0; i<n+1; i++)
            list.add(new ArrayList<>());

        for(int i:map.keySet())
            list.get(map.get(i)).add(i);

        int[] res = new int[k];
        int p=0;
        for(int i=n; i>=0 && p<k; i--){
            if(!list.get(i).isEmpty()){
                for(int el:list.get(i))
                    res[p++] = el;
            }
        }
        // System.out.println(list);
        return res;
    }
}
