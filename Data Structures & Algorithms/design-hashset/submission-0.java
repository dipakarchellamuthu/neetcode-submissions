class MyHashSet {

    int[] set;
    int size;

    public MyHashSet() {
        set = new int[10001];
        size = -1;
    }
    
    public void add(int key) {
        for(int i=0; i<=size; i++)
            if(set[i]==key) return;
        set[++size] = key;
    }
    
    public void remove(int key) {
        boolean found = false;
        int i;
        for(i=0; i<=size; i++){
            if(set[i]==key){
                found = true;
                break;
            }
        }

        if(found){
            for(;i<=size; i++)
                set[i] = set[i+1];
            size--;
        } 

    }
    
    public boolean contains(int key) {
        for(int i=0; i<=size; i++)
            if(set[i]==key)
                return true;
        return false;
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */