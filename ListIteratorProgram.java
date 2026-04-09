package collectionHeirarchyPrograms;

import java.util.ArrayList;
import java.util.ListIterator;

public class ListIteratorProgram {

	public static void main(String[] args) {
		ArrayList<String> a1= new ArrayList<String>();
		a1.add("Ruby");
		a1.add("Rocky");
		a1.add("Liti");	
		a1.add("Ladoo");
		System.out.println(a1);
		ListIterator<String> i1=a1.listIterator();
		System.out.println("Iteration in forward direction");
		while(i1.hasNext())
		{
			System.out.println(i1.next());
		}
		System.out.println("Iteration in backward direction");
		while(i1.hasPrevious())
		{
			System.out.println(i1.previous());
		}
		
	}

}
