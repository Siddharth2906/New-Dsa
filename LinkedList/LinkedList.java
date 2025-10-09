package LinkedList;

import java.util.List;

public class LinkedList {

    public static ListNode head;

    public static class ListNode {
        private int data;
        private ListNode next;

        public ListNode(int data) {
            this.data = data;
            this.next = null;
        }

    }

    // print linked list

    public static void print() {
        ListNode current = head;
        while (current != null) {
            System.out.print(current.data + "->");
            current = current.next;
        }
        System.err.println();
    }

    // find the length of linked list

    public static int length() {
        int count = 0;
        ListNode current = head;
        while (current != null) {
            count++;
            current = current.next;

        }

        return count;

    }

    // insert beginnning at the list
    public static void insertfirst(int data) {
        ListNode newnode = new ListNode(data);
        if (head == null) {
            head = newnode;
        }
        newnode.next = head;
        head = newnode;

    }

    // insert at the end

    public static void lastInsert(int data) {
        ListNode newNode = new ListNode(data);

        if (head == null) {
            head = newNode;
            return;
        }
        ListNode current = head;

        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;

    }

    // insert a node at given postion

    public static void insertatIndex(int data, int index) {
        ListNode newnNode = new ListNode(data);
        if (index == 1) {
            newnNode.next = head;
            head = newnNode;
            return;

        }

        ListNode current = head;
        int count = 1;
        while (count < index - 1) {
            current = current.next;
            count++;
        }

        newnNode.next = current.next;
        current.next = newnNode;

    }

    // delete first
    public static int deleteFirst() {
        if (head == null) {
            return -1;

        }

        ListNode temp = head;
        head = head.next;
        temp.next = null;
        return temp.data;

    }

    // delete last
    public static int deleteLast() {
        ListNode current = head;
        ListNode prev = current;
        if (head == null) {
            return -1;

        }
        if (head.next == null) {
            head = null;
            return current.data;
        }
        while (current.next != null) {
            prev = current;
            current = current.next;
        }
        prev.next = current.next;

        return current.data;
    }

    // delete at any geiven postion
    public static int deleteatIndex(int index) {
        ListNode current = head;
        ListNode prev = current;

        if (head == null) {
            return -1;
        }
        if (index == 1) {
            head = null;
            return current.data;
        }
        int count = 1;
        while (current != null) {
            if (count == index) {

                break;

            }
            prev = current;
            current = current.next;
            count++;

        }
        prev.next = current.next;
        current.next = null;
        return current.data;

    }

    // search a element in linked list
    public static int searchElement(int element) {

        ListNode current = head;
        int count = 1;
        while (current != null) {
            if (current.data == element) {
                break;
            }
            count++;
            current = current.next;
        }
        return count;
    }

    // Reverese a singly linked list
    public static ListNode reverselist() {
        ListNode current = head;
        ListNode temp = null;
        ListNode prev = null;

        while (current != null) {
            temp = current.next;
            current.next = prev;
            prev = current;
            current = temp;
        }
        return prev;
    }

    // find nth node from the end of an linked list

    public static int findnthLast(int p) {
        ListNode mainptr = head;
        ListNode refptr = head;

        int count = 0;
        while (count < p) {
            refptr = refptr.next;
        }
        while (refptr != null) {
            refptr = refptr.next;
            mainptr = mainptr.next;
        }
        return mainptr.data;

    }
    // remove duplicates from sorted liked list

    public static void removeDuplicate() {
        ListNode current = head;
        ListNode next = null;

        while (current != null) {
            next = current.next;
            if (current.data == next.data) {
                current.next = next.next;
                next.next = null;

            } else {
                current = current.next;
            }
        }
    }

    // insert node in singly linked list sorted

    public static void insertnode(int data) {
        ListNode newNode = new ListNode(data);

        if (head == null) {
            head = newNode;
        }
        ListNode current = head;
        while (current != null && current.next.data < newNode.data) {
            current = current.next;

        }
        newNode.next = current.next;
        current.next = newNode;

    }

    // how to remocve a given key or data node with match data

    public static int removeKey(int key) {
        ListNode current = head;
        ListNode prev = null;

        while (current != null && current.data != key) {
            prev = current;
            current = current.next;

        }

        prev.next = current.next;
        current.next = null;
        return current.data;

    }

    // detect a loop in list

    public static boolean detectLoop() {
        ListNode fastptr = head;
        ListNode slowptr = head;

        while (fastptr != null && fastptr.next != null) {
            fastptr = fastptr.next.next;
            slowptr = slowptr.next;
            if (slowptr == fastptr) {
                return true;
            }
        }

        return false;
    }
    // detect a starting node of loop

    public static ListNode loopNode() {
        ListNode fastptr = head;
        ListNode slowptr = head;
        while (fastptr.next != null && fastptr != null) {
            fastptr = fastptr.next.next;
            slowptr = slowptr.next;
            if (fastptr == slowptr) {
                return getfirstnode(slowptr);
            }
        }
        return null;
    }

    // get node
    public static ListNode getfirstnode(ListNode slowptr) {
        ListNode temp = head;

        while (slowptr != temp) {
            slowptr = slowptr.next;
            temp = temp.next;
        }

        return temp;
    }
    // remove loop

    public static void removeloop() {
        ListNode fastptr = head;
        ListNode slowptr = head;
        while (fastptr != null && fastptr.next != null) {
            removeloopnode(slowptr);
            return;
        }
    }

    public static void removeloopnode(ListNode slowptr) {
        ListNode temp = head;
        while (slowptr.next != temp.next) {
            temp = temp.next;
            slowptr = slowptr.next;

        }
        slowptr.next = null;
    }

    // merge two sorted linked list

    public static ListNode mergeLinkedList(ListNode a, ListNode b) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        while (a != null && b != null) {
            if (a.data <= b.data) {
                tail.next = a;
                a = a.next;
            } else {
                tail.next = b;
                b = b.next;
            }
            tail = tail.next;
        }
        if (a == null) {
            tail.next = b;

        } else {
            tail.next = a;
        }

        return dummy.next;
    }


    // add a singly linked list

    public static ListNode addlist(ListNode a,ListNode b){
    ListNode dummy= new ListNode(0);
    ListNode tail = dummy;
    int carry=0;
    while(a!=null || b!=null){
        int x= (a!=null)?a.data:0;
        int y=(b!=null)?b.data:0;
        int sum= carry+x+y;
        carry=sum/10;
        tail.next=new ListNode(sum%10);
        tail=tail.next;
        if(a!=null)a=a.next;
        if(b!=null)b=b.next;
    }
    if(carry>0){
        tail.next=new ListNode(carry);
    }
    return dummy.next;
    }
    public static void main(String[] args) {

        head = new ListNode(1);
        ListNode second = new ListNode(2);
        ListNode third = new ListNode(3);

        head.next = second;
        second.next = third;
        insertfirst(9);
        insertfirst(8);
        insertfirst(7);
        lastInsert(0);
        // insertatIndex(10, 2);
        // deleteFirst();
        // deleteLast();
        // reverselist();
        // deleteatIndex(3);
        // head=reverselist();
        print();

        System.out.println(length());

    }
}
