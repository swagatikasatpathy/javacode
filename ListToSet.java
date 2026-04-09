package collectionHeirarchyPrograms;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ListToSet {

	public static void main(String[] args) {
		List<Integer> l1=new ArrayList<Integer>();
		l1.add(10);
		l1.add(2);
		l1.add(3);
		l1.add(4);
		System.out.println(l1);
		
		Set<Integer> s1= new HashSet<Integer>(l1);
		System.out.println(s1);
	}

}
