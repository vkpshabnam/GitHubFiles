package exam2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class iteratorPrgrm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> l=new ArrayList<Integer>();
		l.add(10);
		l.add(12);
		l.add(23);
		l.add(57);
		l.add(9);
		System.out.println(l);
		Iterator<Integer> i=l.iterator();
		while(i.hasNext())
		{
			
			System.out.println(i.next());
		}
		
		
	}

}
