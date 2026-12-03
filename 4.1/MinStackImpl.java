public class MinStackImpl implements MinStack<Integer> {
    private static class Node {
        int val;
        int curMin;
        Node next;

        Node(int val, int curMin, Node next) {
            this.val = val;
            this.curMin = curMin;
            this.next = next;
        }
    }

    private Node topNode;

    @Override
    public void push(Integer value) {
        int m = value;
        if (topNode != null && topNode.curMin < m) {
            m = topNode.curMin;
        }
        topNode = new Node(value, m, topNode);
    }

    @Override
    public Integer pop() {
        int x = topNode.val;
        topNode = topNode.next;
        return x;
    }

    @Override
    public Integer top() {
        return topNode.val;
    }

    @Override
    public Integer min() {
        return topNode.curMin;
    }
}
