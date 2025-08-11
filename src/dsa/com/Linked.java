package dsa.com;

public class Linked {
private Node head;
private Node tail;
private int length;

class Node{
    int value;
    Node next;
    Node(int value){
        this.value=value;

    }

}
public Linked(int value){
    Node newNode=new Node(value);
    head = newNode;
    tail=newNode;
    length =1;

}




    public void append(int value){
        Node newNode=new Node(value);
        if (length==0){
            head=newNode;
            tail=newNode;
        }else{
            tail.next=newNode;
            tail=newNode;
        }
        length++;
    }



    public void prepend(int value) {
        Node newNode = new Node(value);

        if (length == 0) {
            head = newNode;
            tail = newNode;
        } else {

              newNode.next=head;
              head=newNode;


        }
        length++;
    }



    public Node del_first(){
    Node temp=head;
    if (length==0) return null;
        System.out.println("Removed first node : "+temp.value);

    head=head.next;
    temp.next=null;
    length--;
    if (length==0){
        tail=null;

    }
    return temp;
    }


//    public Node Position_del(int num){
//    Node temp=head;
//   Node next=temp.next;
//    if (length==0) return null;
//    while(temp.next!=null){
//        if (temp.next.value==num){
//            temp=null;
//            head.next=next;
//
//        }
//
//    }
//        System.out.println("Removed element is :"+ temp.value);
//    return temp;
//    }



    public Node tail_del(){
    Node temp=head;
    Node pre=head;
if (length==0)return null;

while(temp.next!=null){
pre=temp;
temp=temp.next;
}
tail=pre;
        System.out.println("Removed node is : "+tail.next.value);
tail.next=null;
length--;
if (length==0){
    head=null;
    tail=null;

}
return temp;
    }



public void printList(){
    Node temp= head;
    while(temp!=null){
        System.out.println(temp.value);
        temp =temp.next;
    }
}
public void getHead(){
    System.out.println("Head: "+head.value);
}
public void getTail(){
    System.out.println("Tail: "+tail.value);

}
public void getLength()
{
    System.out.println("Length: "+ length);
}


public Node getvalue_byIndex(int index){
    Node temp=head;
    if (index<0||index>=length){
        return null;
    }
    for (int i=0;i<index;i++){
        temp=temp.next;
    }

    return temp;
}
public Node setValue_byIndex(int index, int value){
    Node temp=getvalue_byIndex(index);
    if (index<0||index>length){
        return null;
    }
    System.out.println("choosen value to be changed: "+temp.value);
    temp.value=value;
    System.out.println("Changed value: "+temp.value);
    return temp;
}
public boolean insert(int index, int value){
    Node temp=getvalue_byIndex(index-1);
    Node newNode=new Node(value);
    if (index==0){
        prepend(value);
    } else if (index==length) {
        append(value);
    }
    else {
        newNode.next = temp.next;
        temp.next = newNode;
        length++;
    }


    return true;
}

public Node remove_at_position(int index){
    Node prev=getvalue_byIndex(index-1);
    if (index==0){
        return del_first();
    }
    else if (index==length-1){
        return tail_del();
    }
    Node temp=prev.next;
    prev.next=temp.next;
    temp=null;
    length--;
    return null;
}

public void reverse(){
    Node temp=head;
    head=tail;
    tail=temp;
    Node after = temp.next;
    Node before =null;
    for (int i=0;i<length;i++){
        after =temp.next;
        temp.next=before;
        before =temp;
        temp=after;
    }
}


}
