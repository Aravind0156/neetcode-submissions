class MyHashSet {
    private static final int BUCKETS = 1000;
    private static final int BUCKET_ITEMS = 1001; // +1 handles key = 1,000,000
    private boolean[][] storage;

    public MyHashSet() {
        storage = new boolean[BUCKETS][];
    }

    private int hash1(int key) {
        return key % BUCKETS;
    }

    private int hash2(int key) {
        return key / BUCKETS;
    }

    public void add(int key) {
        int b = hash1(key);
        if (storage[b] == null) {
            storage[b] = new boolean[BUCKET_ITEMS];
        }
        storage[b][hash2(key)] = true;
    }

    public void remove(int key) {
        int b = hash1(key);
        if (storage[b] != null) {
            storage[b][hash2(key)] = false;
        }
    }

    public boolean contains(int key) {
        int b = hash1(key);
        return storage[b] != null && storage[b][hash2(key)];
    }
}
