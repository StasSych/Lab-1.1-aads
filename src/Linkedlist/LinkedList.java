package Linkedlist;
import Linkedlist.Node;
public class LinkedList {

    Node head;
    Node tail;
    int length = 0;

    public int getLength() {
        return length;
    }

    public LinkedList(){
        head = null;
        tail = null;
    }

    public void AddFirst(int Data){
Node curr = new Node(Data);
if(head == null){
    head = curr;
} else {
    curr.next = head;
    head = curr;
}
length += 1;
    }
    public void AddLast(int Data){
Node curr = new Node(Data);
        if (head == null)
        {
            head = curr;
            return;
        }
        var temp = head;
        while (temp.next != null)
        {
            temp = temp.next;
        }
        temp.next = curr;
        this.length += 1;
    }

    public void RemoveFirst() {
        if (IsEmpty()) { return; }
        else if (length == 1)
        {
            head = null;
            length = 0;
        }
        else {
            head = head.next;
            length -= 1;
        }
    }

    public void RemoveLast() {

        if (IsEmpty()) { return; }
        else if (length == 1)
        {
            head = null;
            tail = null;
            length = 0;
        }
    }

    public String GetFirst() {
        String result = "";
        if (head == null) {
            result += "Список пустий!";
            return result;
        }
        result += "[" + head.data + "]";
        return result;
    }

    public String GetLast() {
        String result = "";
        if (head == null)
        {
            result += "Список пустий!";
            return result;
        }
        var current = head;
        while (current.next != null)
        {
            current = current.next;
        }
        result += "[" + current.data + "]";
        return result;
    }
    public String ShowList() {
        String result = "";
        if (head == null) {
            result += "Список пустий!";
            return result;
        }
        result += "[" + head.data + "]";
        Node curr = head.next;
        while (curr != null) {
            result += " <==> " + "[" + curr.data + "]";
            curr = curr.next;
        }
        return result;}

    public boolean IsEmpty() {
        if (length == 0) {
            return true;
        }
        else
        {
            return false;
        }
    }
}