package javaPrograms;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class FindRepeatingArrayElement {

	public static void main(String[] args) {
		int[] arr= {4,2,3,5,1,2,4};
		HashMap<Integer,Integer> map=new HashMap<Integer,Integer>();
		int counter=1;
		for(int i=0;i<arr.length;i++)
		{
			if(map.containsKey(arr[i]))
			{
				map.put(arr[i], map.get(arr[i])+1);
			}
			else
			{
				map.put(arr[i], counter);
			}
		}
		for(Map.Entry<Integer, Integer> entryMap:map.entrySet())
		{
			if(entryMap.getValue()>1)
			{
				System.out.println("Repeating elements :"+entryMap.getKey());
			}
		}

	}

}
