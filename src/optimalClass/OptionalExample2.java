package optimalClass;

import java.util.Optional;

public class OptionalExample2 {

	static String getDefault() {
		System.out.println("Default method called");
		return "Hello";
	}

	public static void main(String[] args) {

		Optional<String> name = Optional.of("Rahul Verma");

		// orElseGet is lazy
		String value = name.orElseGet(() -> getDefault());

		System.out.println(value);
	}
}
