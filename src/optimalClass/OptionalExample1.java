package optimalClass;
import java.util.Optional;
public class OptionalExample1 {
	public static Optional<String> getCity() {

		// ofNullable() is used because value can be null
		return Optional.ofNullable(null); }
	public static void main(String[] args) {

		// Calling getCity() method
		// city will hold an Optional object, not a String
		Optional<String> city = getCity();
		// ifPresent() checks
		// If value is present -> execute lambda
		// If value is absent (null) → do nothing
		city.ifPresent(c -> System.out.println(c.toUpperCase()));

		// orElse() provides a default value
		// If city has value -> return that value
		// If city is empty -> return "Jammu"
		String result = city.orElse("Jammu");

		// Printing the result
		System.out.println(result);

		// Creating Optional with a non-null value
		// Optional.of() MUST NOT receive null
		Optional<String> name = Optional.of("Rahul");

		// orElseThrow():
		// If value is present → return value
		// If value is absent → throw NoSuchElementException
		System.out.println(name.orElseThrow());
	}
}
