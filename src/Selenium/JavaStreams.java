package Selenium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.testng.Assert;

import com.google.common.base.Strings;

public class JavaStreams {

	public static void main(String[] args) {
		
		
	
	}
	
	public void streamFilter() {
		ArrayList<String> names = new ArrayList<String>();
		names.add("Esha");
		names.add("Anup");
		names.add("Krishiv");
		names.add("Leela");
		names.add("Sayli");
		
		Long c =names.stream().filter(s->s.startsWith("A")).count();
		System.out.print(c);
		
		Long d = Stream.of("Esha", "Anup", "Krishiv", "Leela", "Sayli").filter(s-> s.endsWith("v")).count();
		System.out.print(d);
		
		names.stream().filter(s->s.length()>4).limit(1).forEach(s -> System.out.println(s));
		
	}
	
	public void streamMap() {
		ArrayList<String> names = new ArrayList<String>();
		names.add("Esha");
		names.add("Anup");
		names.add("Krishiv");
		names.add("Leela");
		names.add("Sayli"); 
		
		
		//print names which starts with E with uppercase
		Stream.of("Esha", "Anup", "Krishiv", "Leela", "Sayli").filter(s-> s.startsWith("E"))
		.map(s->s.toUpperCase())
		.forEach(s->System.out.println(s));
		
		//print names which have first letter as a with uppercase and sorted
		List<String> names1 = Arrays.asList("Abhijeet", "Don", "Alekhya", "Adam", "Rama");
		names1.stream().filter(s->s.startsWith("A")).sorted().map(s->s.toUpperCase()).forEach(s->System.out.println(s));
		
		//Merging two different lists
		Stream<String> newStream = Stream.concat(names.stream(), names1.stream());
		boolean check = newStream.anyMatch(s->s.equalsIgnoreCase("Don"));
		Assert.assertTrue(check);
		
	}
	
	public void streamCollect() {
		List<String> ls = Stream.of("Abhijeet", "Don", "Alekhya", "Adam", "Rama")
				.filter(s->s.endsWith("a"))
				.map(s->s.toLowerCase())
				.collect(Collectors.toList());
		System.out.print(ls.get(1));
		
		//print unique numbers from the array
		//sort the array and get the 3rd index
		List<Integer> values = Arrays.asList(1, 5, 6, 3, 6 ,2, 6, 8, 5);
		values.stream().distinct().forEach(s->System.out.println(s));
		
		List<Integer> li = values.stream().distinct().sorted().collect(Collectors.toList());
		li.get(2);
	}
	
	public void practice() {
		//1- Filter even numbers from a list
		List<Integer> n = Arrays.asList(2, 5, 8, 11, 14);
		List<Integer> evens = n.stream().filter(s->s%2==0).collect(Collectors.toList());
		System.out.println(evens);
		
		//2- Convert list of strings to uppercase
		List<String> fruits = Arrays.asList("apple", "banana", "cherry");
		List<String> newFruits = fruits.stream().map(s->s.toUpperCase()).collect(Collectors.toList());
		System.out.print(newFruits);
		
		//3- Get names starting with "A"
		List<String> names = Arrays.asList("Anu", "Ravi", "Asha", "John");
		List<String> aNames = names.stream().filter(s-> s.startsWith("A")).collect(Collectors.toList());
		System.out.println(aNames);
		
		//4- Squares of numbers
		List<Integer> nums = Arrays.asList(1, 2, 3, 4);
		List<Integer> squares = nums.stream().map(s-> s*s).collect(Collectors.toList());
		System.out.println(squares);
		
		//5- Sum of all numbers
		List<Integer> nums1 = Arrays.asList(4, 7, 2, 9);
		int sum = nums1.stream().mapToInt(x -> x).sum();
		System.out.println(sum);
		
		//6- Find the 1st element > 10
		List<Integer> nums2 = Arrays.asList(4, 7, 12, 8, 19);
		int num = nums2.stream().filter(s-> s>10).findFirst().orElse(-1);
		System.out.println(num);
		
		//Sort a list
		List<Integer> nums3 = Arrays.asList(5, 1, 4, 2);
		List<Integer> sortedNum = nums3.stream().sorted().collect(Collectors.toList());
		System.out.println(sortedNum);	
		
		//Find Duplicate elements
		List<Integer> nums4 = Arrays.asList(1, 2, 3, 2, 4, 1);
		
		Set<Integer> seen = new HashSet<>();
		List<Integer> duplicates = nums4.stream().filter(x->!seen.add(x)).collect(Collectors.toList());
		System.out.println(duplicates);
		
		//Count frequency of each word
		List<String> words = Arrays.asList("apple", "banana", "apple", "orange");
		Map<String, Long> freq = words.stream()
				.collect(Collectors.groupingBy(w-> w, Collectors.counting()));
		System.out.println(freq);
		
		//FlatMap – Convert list of lists into a single list
		List<List<Integer>> list = Arrays.asList(
		        Arrays.asList(1, 2),
		        Arrays.asList(3, 4),
		        Arrays.asList(5)
		);
		
		List<Integer> flat = list.stream().flatMap(Collection::stream).collect(Collectors.toList());
		System.out.println(flat);
	}

}
