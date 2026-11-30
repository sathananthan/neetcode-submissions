class LRUCache {
// Doubly Linked List Node
    class Node {
        int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final Map<Integer, Node> map;

    // Dummy head and tail nodes
    private final Node head;
    private final Node tail;
    
    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();

        head = new Node(-1, -1);
        tail = new Node(-1, -1);

        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        if (!map.containsKey(key)) {
            return -1;
        }

        Node node = map.get(key);

        // Mark as recently used
        remove(node);
        insertAtHead(node);

        return node.value;
    }
    
    public void put(int key, int value) {
        // Key already exists
        if (map.containsKey(key)) {

            Node node = map.get(key);
            node.value = value;

            // Mark as recently used
            remove(node);
            insertAtHead(node);

        } else {

            // Create new node
            Node node = new Node(key, value);

            map.put(key, node);
            insertAtHead(node);

            // Check capacity
            if (map.size() > capacity) {

                // Remove least recently used node
                Node lru = tail.prev;

                remove(lru);
                map.remove(lru.key);
            }
        }
    }

    // Remove a node from the linked list
    private void remove(Node node) {

        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    // Insert node immediately after head
    private void insertAtHead(Node node) {

        node.next = head.next;
        node.prev = head;

        head.next.prev = node;
        head.next = node;
    }
}
