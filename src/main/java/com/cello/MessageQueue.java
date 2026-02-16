package com.cello;


public class MessageQueue {
    private Node head;
    private Node tail;
    private int size;
    private int maxCapacity;
    private int retryInterval = 10;

    public MessageQueue() {
        this.head = this.tail = null;
    }

    public void append(Notification data){
        Node msg = new Node(data);
        if(head == null){
            head = tail = msg;
        } else {
            if(size >= maxCapacity){
                throw new IllegalStateException("Max capacity! Try again in " + retryInterval + " seconds!.\n");
            }
            if(msg.getNext() != null){
                throw new IllegalArgumentException("Message is already in a queue.\n");
            }
            tail.setNext(msg);
            tail = msg;
        }
            size++;
            System.out.println("New message {type: " + data.getType() + " from " + data.getProvider() + " } to the queue. Queue size: " + size);
    }

    public Node pop(){
        if(head == null){
            throw new RuntimeException("Queue is empty");
        }

        Node temp = head;
        head = head.getNext();
        size--;
        System.out.println("Message comsumed. Queue size: " + size);
        return temp;
    }

    public Node peek(){
        if(head == null){
            throw new RuntimeException("Queue is empty");
        }
        return head;
    }

    public int length(){
        return size;
    }

    public MessageQueue setCapacity(int capacity){
        maxCapacity = capacity;
        return this;
    }

    public MessageQueue SetRetryInterval(int retryInterval){
        this.retryInterval = retryInterval;
        return this;
    }


    static public class Node implements IQueueable {
        private Node next;
        private Notification data;

        public Node(Notification data) {
            this.next = null;
            this.data = data;
        }

        @Override
        public void setNext(Node nextNode){
            this.next = nextNode;
        }

        public Node getNext(){
            return next;
        }

        public Notification getData(){
            return data;
        }
    }


    interface IQueueable {
        void setNext(Node nextNode);
        IQueueable getNext();
    }
}
