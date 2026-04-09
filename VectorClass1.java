package collectionHeirarchyPrograms;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Vector;

public class VectorClass1 {
public static void main(String[] args) {
	Vector<Integer> v1=new Vector<Integer>();
	v1.addElement(1);
	v1.addElement(2);
	v1.addElement(3);
	v1.addElement(4);
	System.out.println(v1);
	Enumeration<Integer> e1=v1.elements();
	System.out.println("Iteration in forward direction");
	while(e1.hasMoreElements())
	{
		System.out.println(e1.nextElement());
	}
	ListIterator<Integer> l1= v1.listIterator();
	System.out.println("Iteration in forward direction");
	while(l1.hasNext())
	{
		System.out.println(l1.next());
	}
	System.out.println("Iteration in backward direction");
	while(l1.hasPrevious())
	{
		System.out.println(l1.previous());
	}	
    Iterator<Integer> i1=v1.iterator();
    System.out.println("Iteration in forward direction");
	while(i1.hasNext())
	{
		System.out.println(i1.next());
	}
			
	}

}
