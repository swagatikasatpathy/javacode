package collectionHeirarchyPrograms;

import java.util.ArrayList;
import java.util.Iterator;

public class IteratorProgram {

	public static void main(String[] args) {
		
	ArrayList<String> a1= new ArrayList<String>();
	a1.add("Ruby");
	a1.add("Rocky");
	a1.add("Liti");	
	a1.add("Ladoo");
	System.out.println(a1);
	  Iterator<String> i1= a1.iterator();
	  System.out.println("Iteration in Forward Direction");
	  while(i1.hasNext())
	  {
		System.out.println(i1.next());
	   
	  }  
	  
		
	}

}
