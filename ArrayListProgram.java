package collectionHeirarchyPrograms;

import java.util.ArrayList;

public class ArrayListProgram {

	public static void main(String[] args) {
		
   ArrayList<Integer> a1= new ArrayList<Integer>();
   a1.add(100);
   a1.add(200);	
   a1.add(1000);	
   a1.add(1100);
   
   for(int i=0;i<a1.size();i++)
   {
	  a1.get(i);
	  System.out.println(a1.get(i));
   }   
		
	}

}

