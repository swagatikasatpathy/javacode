package collectionHeirarchyPrograms;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SetPropertyClass {

	public static void main(String[] args) {
		Set<Integer> s1= new HashSet<Integer>();
		s1.add(null);
		s1.add(1);
		s1.add(2);
		s1.add(null);
		s1.add(3);
		s1.add(4);
		System.out.println(s1);
		Iterator<Integer> i1=s1.iterator();
		while(i1.hasNext())
		{
			System.out.println(i1.next());
		}
		
	}

}
