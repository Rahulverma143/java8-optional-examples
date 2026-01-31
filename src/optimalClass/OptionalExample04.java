package optimalClass;


import java.util.Optional;

public class OptionalExample04 {

    public static Optional<String> getName() {
        String name = "Rahul verma";
        return Optional.ofNullable(name);
    }

    public static void main(String[] args) {

        Optional<String> nameOptional = getName();
        System.out.println(nameOptional.orElse("null return"));

    }
}
