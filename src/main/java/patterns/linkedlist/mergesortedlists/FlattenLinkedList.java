package patterns.linkedlist.mergesortedlists;


/**
 * https://www.techiedelight.com/flatten-linked-list/
 */
class FlattenLinkedList {
    Node head;

    public static void main(String args[]) {
        flattenList();
    }

    protected static void flattenList() {
        FlattenLinkedList L = new FlattenLinkedList();

        L.head = L.push(L.head, 30);
        L.head = L.push(L.head, 8);
        L.head = L.push(L.head, 7);
        L.head = L.push(L.head, 5);

        L.head.right = L.push(L.head.right, 20);
        L.head.right = L.push(L.head.right, 10);

        L.head.right.right = L.push(L.head.right.right, 50);
        L.head.right.right = L.push(L.head.right.right, 22);
        L.head.right.right = L.push(L.head.right.right, 19);

        L.head.right.right.right = L.push(L.head.right.right.right, 45);
        L.head.right.right.right = L.push(L.head.right.right.right, 40);
        L.head.right.right.right = L.push(L.head.right.right.right, 35);

        // flatten the list
        L.head = L.flatten(L.head);

        L.printList();
    }

    Node mergeIterative(Node a, Node b) {
        Node dummy = new Node(0);
        Node result = dummy;

        while (a != null && b != null) {
            if (a.data < b.data) {
                result.down = a;
                a = a.down;
            } else {
                result.down = b;
                b = b.down;
            }
            result = result.down;
        }
        while (a != null) {
            result.down = a;
            result = result.down;
            a = a.down;
        }

        while (b != null) {
            result.down = b;
            result = result.down;
            b = b.down;
        }
        return dummy.down;
    }

    //+------+-----------------------+---------------------------------------+
    //| Step | Function Call Context | Action Taken                          |
    //+------+-----------------------+---------------------------------------+
    //| 1    | flatten(A)            | Calls flatten(B)                      |
    //| 2    | flatten(B)            | Calls flatten(C)                      |
    //| 3    | flatten(C)            | Calls flatten(D)                      |
    //| 4    | flatten(D)            | Returns D (Base case: no more right)  |
    //+------+-----------------------+---------------------------------------+
    //| 5    | Back in flatten(C)    | root.right becomes D                  |
    //|      |                       | Merges C and D -> [CD]                |
    //+------+-----------------------+---------------------------------------+
    //| 6    | Back in flatten(B)    | root.right becomes [CD]               |
    //|      |                       | Merges B and [CD] -> [BCD]            |
    //+------+-----------------------+---------------------------------------+
    //| 7    | Back in flatten(A)    | root.right becomes [BCD]              |
    //|      |                       | Merges A and [BCD] -> [ABCD]          |
    //+------+-----------------------+---------------------------------------+
    //| 8    | Final Return          | Returns the fully flattened [ABCD]    |
    //+------+-----------------------+---------------------------------------+
    Node flatten(Node root) {
        if (root == null || root.right == null) {
            return root;
        }

        root.right = flatten(root.right);

        root = mergeIterative(root, root.right);

        return root;
    }

    Node push(Node head_ref, int data) {
        Node new_node = new Node(data);
        new_node.down = head_ref;
        head_ref = new_node;

        return head_ref;
    }

    void printList() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.down;
        }
        System.out.println();
    }

    class Node {
        int data;
        Node right, down;

        Node(int data) {
            this.data = data;
            right = null;
            down = null;
        }

        @Override
        public String toString() {
            return "" + this.data;
        }
    }
}