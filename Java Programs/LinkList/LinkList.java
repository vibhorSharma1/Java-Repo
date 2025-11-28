package LinkList;

public class LinkList {
    class Node{
        int data;
        Node next;

        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    

    public static Node head=null;
    public static Node tail=null;

    //Add the node at First position of the LinkList
    public void addAtFirst(int data){
        Node newNode=new Node(data);
        if(head==null){
            head=tail=newNode;
        }
        newNode.next=head;
        head=newNode;
    }
    // Add the node at the last positiion of the Linklist
    public void addAtLast(int data){
        Node newNode=new Node(data);
        if(tail==null){
            head=tail=newNode;
        }
        tail.next=newNode;
        tail=newNode;
    }
    //Add node at any index
    public void addAtAnyPosition(int data, int position){
        Node newNode=new Node(data);
        Node temp=head;
        for(int i=0;i<position-2;i++){
            temp=temp.next;
        }
        newNode.next=temp.next;
        temp.next=newNode;
    }
    //Delete the 1st node from the linklist
    public void deleteFromStart(){
        if(head==null){
            return;
        }
        head=head.next;
    }
    //Delete the last node from the linkList
    public void deleteFromTheLast(){
        if(tail==null){return;}
        tail.next=null;
    }
    //Delete from any index 
    public void deleteFromAnyIndex(int position){
        Node temp=head;
        for(int i=0;i<position-2;i++){
            temp=temp.next;
        }
        temp.next=temp.next.next;
    }
    //Display the linklist in a proper way
    public void Display(){
        Node temp=head;
        if(head==null){
            System.out.println("LinkList is empty");
        }
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
    }
    //Size of LinkList
    public void sizeOfLinkList(){
        Node temp=head;
        int c=0;
        while(temp!=null){
            temp=temp.next;
            c++;
        }
        System.out.println("Size:"+c);
    }
    public static void main(String[] args) {
        LinkList ll=new LinkList();
        ll.Display();
        ll.addAtFirst(0);
        ll.addAtLast(2);
        ll.addAtAnyPosition(1, 2);
        ll.Display();
        System.out.println("Deletion");
        ll.deleteFromAnyIndex(2);
        ll.Display();
        ll.deleteFromStart();
        ll.Display();
        ll.deleteFromTheLast();
        ll.Display();
    }
}
