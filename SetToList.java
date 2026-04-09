package collectionHeirarchyPrograms;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SetToList {

	public static void main(String[] args) {
	
		Set<Integer> s1= new HashSet<Integer> ();
		s1.add(10);
		s1.add(20);
		s1.add(30);
		s1.add(40);
		System.out.println(s1);
		
		List<Integer> l1= new ArrayList<Integer> (s1);
		System.out.println(l1);
	}

}
