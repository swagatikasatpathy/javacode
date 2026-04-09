package collectionHeirarchyPrograms;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ListPropertyClass {

	public static void main(String[] args) {
		List<String> l1=new ArrayList<String>();
		l1.add(null);
	    l1.add("Ruby");
	    l1.add("Ladoo");
	    l1.add(null);
	    System.out.println(l1);
	    System.out.println(l1.get(3));
	    Iterator<String> i1=l1.iterator();
	    System.out.println("Iterating in forward direction");
	    while(i1.hasNext())
	    {
	    	System.out.println(i1.next());
	    }
	    ListIterator<String> i2= l1.listIterator();
	    System.out.println("Iterating in forward direction");
	    while(i2.hasNext())
	    {
	    	System.out.println(i2.next());
	    } 
	    System.out.println("Iterating in backward direction");
	    while(i2.hasPrevious())
	    {
	    	System.out.println(i2.previous());
	    }
	    
	    
	}

}
