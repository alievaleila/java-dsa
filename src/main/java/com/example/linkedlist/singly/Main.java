package com.example.linkedlist.singly;

public class Main {
    public static void main(String[] args) {
        SinglyLinkedList sLL=new SinglyLinkedList();
//        sLL.createSinglyLinkedList(5);
//        System.out.println(sLL.head.value);
        sLL.insertInLinkedList(11,0);
        sLL.insertInLinkedList(10,1);
        sLL.insertInLinkedList(9,6);
        sLL.deleteSLL();
        sLL.traverseSinglyLinkedList();
        sLL.searchNode(11);
//        System.out.println(sLL.head.next.next.value);
    }
}
