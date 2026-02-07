package queue;

import java.util.Arrays;

public class IntQueue {
    private int[] elements;
    private int front;
    private int rear;
    private int size;
    private int capacity;


    public IntQueue(int initialCapacity) {
        if (initialCapacity <= 0) {
            initialCapacity = 10;
        }
        this.capacity = initialCapacity;
        this.elements = new int[capacity];
        this.front = 0;
        this.rear = 0;
        this.size = 0;
    }


    public IntQueue() {
        this(10);
    }


    public void enqueue(int value) {
        if (size == capacity) {
            resize(capacity * 2);
        }

        elements[rear] = value;
        rear = (rear + 1) % capacity;
        size++;
    }


    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Черга порожня");
        }

        int value = elements[front];
        front = (front + 1) % capacity;
        size--;

        if (size > 0 && size < capacity / 4) {
            resize(capacity / 2);
        }

        return value;
    }


    public boolean isEmpty() {
        return size == 0;
    }


    public int size() {
        return size;
    }


    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Черга порожня");
        }
        return elements[front];
    }


    private void resize(int newCapacity) {
        if (newCapacity < 10) {
            newCapacity = 10;
        }

        int[] newElements = new int[newCapacity];


        for (int i = 0; i < size; i++) {
            newElements[i] = elements[(front + i) % capacity];
        }

        elements = newElements;
        front = 0;
        rear = size;
        capacity = newCapacity;
    }

    public void print() {
        if (isEmpty()) {
            System.out.println("Черга порожня");
            return;
        }

        System.out.print("Черга (зліва - початок, справа - кінець): ");

        for (int i = 0; i < size; i++) {
            int index = (front + i) % capacity;
            System.out.print(elements[index]);

            if (i < size - 1) {
                System.out.print(" <- ");
            }
        }

        System.out.println();


        System.out.println("Розмір: " + size + ", Ємність: " + capacity);
    }


    public void clear() {
        front = 0;
        rear = 0;
        size = 0;

    }

    public Integer getByIndex(int index){

        if(index< 0 || index >= size){

            return null;

        } else {

        int result = elements[index];

        return result;}

    }
    public Integer getSize(){
        return this.size;

    }
    public void deleteByIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }

        for (int i = index; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }
        elements[size - 1] = 0;
        size--;
    }
}
