package org.com.may12.May12Practice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Scanner;
import java.util.TreeMap;

public class Collections {

	public static void arraylists() {
		
	
		
		ArrayList<String> list = new ArrayList<String>();
		
		list.add("Dhoni");
		list.add("Rohith");
		list.add("Shreyas");
		list.add("Pant");
		
		System.out.println(list);
		
		list.add(1, "Bumrah");
		
		System.out.println(list);
		
		list.addFirst("Sachin");
		list.addLast("Vaibhav");
		
		System.out.println(list);
		
		for (String string : list) {
			System.out.println(string);
		}
		System.gc();
		
	}
	
	
	public static void linkdlists() {
		
		LinkedList<String> list = new LinkedList<String>();
		
		list.add("Dhoni");
		list.add("Rohith");
		list.add("Shreyas");
		list.add("Pant");
		
		System.out.println(list);
		
		list.add(1, "Bumrah");
		System.out.println(list);
		
		list.addFirst("Sachin");
		list.addLast("Vaibhav");
		
		System.out.println(list);
		
	}
	
	public static void queues() {
		
		Queue<String> qu = new LinkedList<String>();
		
		qu.add("Cycle");
		qu.add("Bike");
		qu.add("Car");
		
		boolean offer = qu.offer("OFFFER");
		
		System.out.println(qu);
		System.out.println(offer);
		
		String element = qu.element();
		System.out.println(element);
		
		String poll = qu.poll();
		System.out.println(poll);
		
		System.out.println(qu);
		
		String peek = qu.peek();
		
		System.out.println(peek);
		System.out.println(qu);
	}
	
	
	public static void maps() {
		
		Map<Integer, String> maps = new HashMap<Integer, String>();
		
		maps.put(1, "Dhoni");
		maps.put(2, "Rohith");
		maps.put(3, "Bumrah");
		
		System.out.println(maps);
		
		boolean containsKey = maps.containsKey(2);
		
		System.out.println(containsKey);
		
		String string = maps.get(3);
		
		System.out.println(string);
		
		
		
	}
	
	public static void treemap() {
		
		TreeMap<String, String> trmp = new TreeMap<String, String>();
		
		trmp.put("Car", "Polo");
		trmp.put("Train", "Pandiyan");
		trmp.put("Flight", "UnitedAirlines");
		trmp.put("Rocket", "SpaceX");
		
		System.out.println(trmp);
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Transaportation Mode");
		String str1 = sc.nextLine();
		System.out.println("Enter the Model Name For the Transportation You Entered Before");
		String str2 = sc.nextLine();
		
		trmp.put(str1, str2);
				
		
		System.out.println(trmp);
		
	}
	
	
		
		public static void main(String[] args) {
		
			Collections ar =new Collections();
			//ar.arraylists();
			//ar.linkdlists();
			//ar.queues();
			//ar.maps();
			ar.treemap();
			
	}
	
}
