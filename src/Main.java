
import queue.IntQueue;
import Linkedlist.LinkedList;

public class Main{

    static public LinkedList add(IntQueue queue) {
        LinkedList list = new LinkedList();

        while (queue.size() != 0) {
            int elem = queue.getByIndex(0);
            int count = 0;

            while (queue.size() > 0 && queue.getByIndex(0) == elem) {
                count++;
                queue.deleteByIndex(0);
            }


            list.AddLast(count);

            for (int j = 0; j < count; j++) {
                list.AddLast(elem);
            }
        }

        return list;
    }
    public static void main(String[] args) {
        IntQueue queue = new IntQueue(5);


        for (int i = 1; i <= 7; i++) {
            queue.enqueue(i * 10);
            System.out.print("Додано " + (i * 10) + ": ");
            queue.print();
        }


        for (int i = 0; i < 3; i++) {
            int removed = queue.dequeue();
            System.out.print("Видалено " + removed + ": ");
            queue.print();
        }

        LinkedList list = new LinkedList();
        list.AddFirst(12);
        list.AddFirst(34);
        list.AddLast(56);
        System.out.print(list.ShowList() + "\n");
        list.RemoveFirst();
        System.out.print(list.ShowList() + "\n");


        LinkedList result = add(queue);
        System.out.print(result.ShowList() + "\n");

    }
}