package io.github.ratnakumar16.dsa;

import java.util.*;

public final class SinglyLinkedList<T> {
    private static final class Node<T> {
        final T value; Node<T> next;
        Node(T value) { this.value = value; }
    }
    private Node<T> head, tail;
    private int size;

    public void addLast(T value) {
        Node<T> node = new Node<>(value);
        if (tail == null) head = tail = node;
        else { tail.next = node; tail = node; }
        size++;
    }

    public T removeFirst() {
        if (head == null) throw new NoSuchElementException("List is empty");
        T value = head.value;
        head = head.next;
        if (head == null) tail = null;
        size--;
        return value;
    }

    public int size() { return size; }

    public List<T> toList() {
        List<T> out = new ArrayList<>(size);
        for (Node<T> cur = head; cur != null; cur = cur.next) out.add(cur.value);
        return out;
    }
}
