package iterator;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

public class Example {

    public static void main(String[] args){

        LinkedList<String> ll = new LinkedList();

        ll.add("Imdad");
        ll.add("Karimi");
        ll.add("saud");

        Iterator iterator = ll.iterator();

        while(iterator.hasNext()){
            System.out.println(iterator.next());
        }

        ListIterator li = ll.listIterator();

        while(li.hasNext()){
            System.out.println(li.next());
        }
        System.out.println("=======================================");
        while(li.hasPrevious()){
            System.out.println(li.previous());
        }
    }
}
