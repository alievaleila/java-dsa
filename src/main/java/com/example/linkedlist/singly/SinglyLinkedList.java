package com.example.linkedlist.singly;

public class SinglyLinkedList {

    public Node head;
    public Node tail;
    public int size;

    public Node createSinglyLinkedList(int nodeValue){
        Node node=new Node();
        node.next=null;
        node.value=nodeValue;
        head=node;
        tail=node;
        size=1;
        return head;
    }

    //Insert method SinglyLinkedList

    public void insertInLinkedList(int nodeValue, int location){
        Node node=new Node();
        node.value=nodeValue;
        if(head==null){
            createSinglyLinkedList(nodeValue);
            return;
        }else if(location==0){
            node.next=head;
            head=node;
        }else if(location>=size){
            node.next=null;
            tail.next=node;
            tail=node;
        }else{
            Node tempNode=head;
            int index=0;
            while(index<location-1){
                tempNode=tempNode.next;
                index++;
            }

            Node nextNode=tempNode.next;
            tempNode.next=nextNode;
            node.next=nextNode;
        }
        size++;
    }

    //Traverse SinglyLinkedList

    public void traverseSinglyLinkedList(){
        if(head==null){
            System.out.println("SinglyLinkedList doesn't exist.");
        }else{
            Node tempNode=head;
            for(int i=0;i<size;i++){
                System.out.print(tempNode.value);
                if(i!=size-1){
                    System.out.print(" -> ");
                }
                tempNode=tempNode.next;
            }
        }
        System.out.println("\n");
    }

    //Search for a node

    boolean searchNode(int nodeValue){
        if(head!=null){
            Node tempNode=head;
            for (int i = 0; i < size; i++) {
                if(tempNode.value==nodeValue){
                    System.out.println("Found the node at location "+ i+"\n");
                    return true;
                }
                tempNode=tempNode.next;
            }
        }
        System.out.println("Node is not found in the linkedlist");
        return false;
    }

    //Delete entire SinglyLinkedList

    public void deleteSLL(){
        head=null;
        tail=null;
        System.out.println("SinglyLinkedList deleted successfully. ");
    }
}
