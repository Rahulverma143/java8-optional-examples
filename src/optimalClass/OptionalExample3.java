package optimalClass;

import java.util.Optional;

public class OptionalExample3 {

	public static void main(String[] args) {

		Optional<String> name = Optional.of("Rahul Verema");

		String result = name.map(String::toUpperCase) // Transform
				
				.filter(n -> n.length() > 3)           // Condition
				.orElseThrow(() -> new RuntimeException("Invalid Name"));

		System.out.println(result);
	}
}
