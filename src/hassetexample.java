import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;

public class hassetexample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//HashSet    LinkedHashSet   TreeSet
		  HashSet<Integer> set = new HashSet<>();

	        set.add(10);
	        set.add(20);
	        set.add(10);  // duplicate ignored

	        System.out.println(set);
	        
	        
	        HashSet<String> names = new HashSet<>();

	        names.add("Amit");
	        names.add("Ravi");
	        names.add("Amit");   // duplicate (ignore ho jayega)
	        names.add("Jitendra");

	        System.out.println(names);
	        
	        
	        
	        
	        HashSet<String> names1 = new HashSet<>();

	        names1.add("Amit1");
	        names1.add("Ravi1");
	        names1.add("Jitendra joshi");
	        names1.add("Amit1");   // duplicate (ignore ho jayega)

	        Iterator<String> itr = names1.iterator();

	        while (itr.hasNext()) {
	            System.out.println(itr.next());
		
	        }
	        
	        
	        
	        
	        
	        HashMap<Integer, String> map = new HashMap<>();

	        map.put(1, "Hello");
	        map.put(2, "Ravi");
	        map.put(3, "Jitendra");

	        map.put(4, null);

	        System.out.println(map);
	        
	        
	        
	        
	        Hashtable<Integer, String> Table = new Hashtable<>();

	        Table.put(1, "Hello");
	        Table.put(2, "Ravi");
	        Table.put(3, "Jitendra");
	      //  Table.put(4, null);

	        System.out.println(Table);
	        
	        
	      
	                int[] arr = {1, 2, 3, 2, 4, 1,4, 5};

	                HashSet<Integer> set1 = new HashSet<>();

	                for (int i = 0; i < arr.length; i++) {
	                    set1.add(arr[i]);
	                }

	                System.out.println(set1);
	            }
	
	
	

	

	 

}
