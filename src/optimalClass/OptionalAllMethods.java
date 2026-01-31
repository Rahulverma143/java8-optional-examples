package optimalClass;
import java.util.Optional;

public class OptionalAllMethods {

    public static void main(String[] args) {

        Optional<String> emptyOpt = Optional.empty();
       
//        Optional<String> nullableOpt = Optional.ofNullable(null);
        

        Optional<String> valueOpt = Optional.of("Rahul");
      

        if (valueOpt.isPresent()) {
            System.out.println("Value is present");
        }

        valueOpt.ifPresent(v -> 
            System.out.println("Value: " + v)
        );

        String city1 = emptyOpt.orElse("Jammu");
        System.out.println("City1: " + city1);

        String city2 = emptyOpt.orElseGet(() -> "Delhi");
        System.out.println("City2: " + city2);

        Optional<String> upperName = valueOpt.map(v -> v.toUpperCase());
      

        upperName.ifPresent(System.out::println);

        Optional<String> filteredName =
                valueOpt.filter(v -> v.length() > 3);
 

        filteredName.ifPresent(v -> 
            System.out.println("Filtered Name: " + v)
        );


        String result = valueOpt
                .map(String::toUpperCase)     
                .filter(v -> v.startsWith("R")) 
                .orElse("DEFAULT");

        System.out.println("Result: " + result);

        String finalValue = valueOpt.orElseThrow(
                () -> new RuntimeException("Value not found")
        );
      
        System.out.println("Final Value: " + finalValue);


        Optional<Optional<String>> nestedOpt =
                Optional.of(Optional.of("Java"));


        String directValue = valueOpt.get();
        System.out.println("Direct Value: " + directValue);
    }
}
