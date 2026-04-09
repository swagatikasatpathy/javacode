package collectionHeirarchyPrograms;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
public class MapProgram {
public static void main(String[] args) {
	Map<Integer,String> m1=new HashMap<Integer,String>();	
	m1.put(1, "Ruby");
	m1.put(2, "Rocky");
	m1.put(3, "Baba");
	m1.put(4, "Mummy");
	System.out.println(m1);
//Set<Integer> keys=m1.keySet();
for(Integer i1:m1.keySet())
{
	System.out.println(i1);
}
//Collection<String> value=m1.values();
for(String s1:m1.values())
{
System.out.println(s1);	
}
//Set<Entry<Integer,String>> keyValue= m1.entrySet();

for(Entry<Integer,String> i2: m1.entrySet())
{
System.out.println(i2);	
}
Set<Entry<Integer,String>> s2= m1.entrySet();
Iterator<Entry<Integer,String>> s3=s2.iterator();
while(s3.hasNext())
{
System.out.println(s3.next());	
}
	
	
	}

}
