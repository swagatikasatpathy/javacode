package collectionHeirarchyPrograms;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public class SetMethodsClass {
     public static void main(String[] args)
	{
	Set<String> s1= new HashSet<String>();
	s1.add("ruby@gmail.com");
	s1.add("rocky@gmail.com");
	s1.add("liti@gmail.com");
	s1.add("ladoo@gmail.com");
	System.out.println(s1);
	System.out.println(s1.remove("ruby@gmail.com"));
	System.out.println(s1);
	System.out.println(s1.contains("ladoo@gmail.com"));
	Set<String> s2= new HashSet<String>();
	s2.add("runei@gmail.com");
	s2.add("santosh@gmail.com");
	System.out.println(s2);
	s2.addAll(s1);
	System.out.println(s2);
	System.out.println(s2.removeAll(s1));
	System.out.println(s2.containsAll(s1));
	System.out.println(s2.isEmpty());
	Iterator<String> i1= s2.iterator();
	while(i1.hasNext())
	{
		System.out.println(i1.next());
	 }
	}
	}


