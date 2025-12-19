package Palindrom;

import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Reversejav8 {

	public static void main(String[]args) {
		List<Integer> list1 = List.of(1,2,3,4,6,8,5,4,10);
		
		
		list1.stream().filter(Reversejav8::isPrime).forEach(System.out::println);
		
		
		
	}
}
