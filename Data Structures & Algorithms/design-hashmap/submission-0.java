class MyHashMap {
    class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    Node keys, values;

    public MyHashMap() {
        keys = null;
        values = null;
    }
    
    public void put(int key, int value) {
        Node tkey = keys;
        Node tval = values;

        if(tkey == null){
            keys = new Node(key);
            values = new Node(value);
            return;
        }

        while(tkey.next != null){
            if(tkey.data == key){
                tval.data = value;
                return;
            }
            tkey = tkey.next;
            tval = tval.next;
        }

        if(tkey.data == key){
                tval.data = value;
                return;
        }

        tkey.next = new Node(key);
        tval.next = new Node(value);

    }
    
    public int get(int key) {
        Node tkey = keys;
        Node tval = values;

        while(tkey != null){
            if(tkey.data == key)
                return tval.data;

            tkey = tkey.next;
            tval = tval.next;
        }
        return -1;
    }
    
    public void remove(int key) {
        Node key1 = keys, key2 = null;
        Node val1 = values, val2 = null;

        while(key1!=null){
            if(key1.data == key){
                if(key2==null){
                    keys = keys.next;
                    values = values.next;
                } 
                else{
                    key2.next = key1.next;
                    val2.next = val1.next;
                }
                return;
            }
            key2 = key1;
            key1 = key1.next;
            val2 = val1;
            val1 = val1.next;
        }
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */