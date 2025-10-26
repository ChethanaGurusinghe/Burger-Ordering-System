class LinkedList<T> {
    private Node<T> head;

    public void add(T data) {
        Node<T> node = new Node<>(data);
        if (head == null) {
            head = node;
        } else {
            Node<T> temp = head;
            while (temp.next != null) temp = temp.next;
            temp.next = node;
        }
    }

    public Node<T> getHead() {
        return head;
    }
}