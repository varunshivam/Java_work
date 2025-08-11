package dsa.com;

public class Main {
    public static void main(String[] args) {
Linked ln=new Linked(4);
ln.append(5);
ln.append(9);
ln.tail_del();
ln.prepend(8);
//ln.Position_del(5);

        ln.prepend(11);

        System.out.println(ln.getvalue_byIndex(2).value);
        ln.del_first();
        System.out.println(ln.setValue_byIndex(5,19));
        ln.setValue_byIndex(2,15);
        ln.insert(1,24);
ln.insert(4,22);

//        ln.del_first();
//        ln.del_first();
//        ln.del_first();
//        System.out.println(ln.del_first());
        ln.remove_at_position(1);
ln.reverse();
        ln.printList();
//        ln.getHead();
//        ln.getTail();
        ln.getLength();
    }
}
