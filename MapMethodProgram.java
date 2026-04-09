package collectionHeirarchyPrograms;

import java.util.HashMap;
import java.util.Map;

public class MapMethodProgram {

	public static void main(String[] args) {
		Map<Integer,String> m1= new HashMap<Integer,String>();
		m1.put(10, "cat");
		m1.put(20, "dog");
		m1.put(30, "sheep");
		m1.put(40, "parrot");
		System.out.println(m1);
		boolean b1=m1.isEmpty();
		System.out.println(b1);
		Map<Integer,String> m2= new HashMap<Integer,String>();
		m2.put(10, "cat");
		m2.put(20, "dog");
        m2.put(30, "sheep");
		m2.put(40, "parrot");
		boolean b2=m1.equals(m2);
		System.out.println(b2);
		System.out.println(m2.remove(10));
		System.out.println(m2);
	}

}
