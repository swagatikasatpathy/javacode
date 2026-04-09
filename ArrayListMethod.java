package collectionHeirarchyPrograms;

import java.util.ArrayList;

public class ArrayListMethod {

	public static void main(String[] args) {
		ArrayList<Integer> a1= new ArrayList<Integer>();
		   a1.add(100);
		   a1.add(200);	
		   a1.add(1000);	
		   a1.add(1100);

		   ArrayList<Integer> a2= new ArrayList<Integer>();
		   a2.add(101);
		   a2.add(201);	
		   
		   System.out.println(a1.equals(a2));
		   a2.addAll(a1);
		   System.out.println(a2);
		   a2.addAll(0, a1);
		   System.out.println(a2);
		  boolean b= a2.containsAll(a1);
		  System.out.println(b);
	}

}
