package collectionHeirarchyPrograms;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ListInterfaceUpcasting {

	public static void main(String[] args) {
		 List<Integer> l1=new ArrayList<Integer>(); 
		 l1.add(10);
		 l1.add(20);
		 l1.add(30);
		 l1.add(40);
		 System.out.println(l1);
		 List<Integer> l2=new ArrayList<Integer>(); 
		l2.add(60);
		l2.add(80);
        System.out.println(l2);
       l2.addAll(l1);
		 System.out.println(l2);
		 l2.remove(0);
		 l2.removeAll(l1);
		 System.out.println(l2);
		 boolean b1= l1.contains(10);
		 System.out.println(b1);
		 boolean b2= l2.containsAll(l1);
		 System.out.println(b2);
		 boolean b3= l2.isEmpty();
		 System.out.println(b3);
	Iterator<Integer>	i1 =l1.iterator();
	System.out.println("Iterating in backward direction");
	while(i1.hasNext())
    {
		System.out.println(i1.next());
	}
	 ListIterator<Integer> i2=l1.listIterator();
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
