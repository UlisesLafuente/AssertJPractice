import org.example.Person;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class Tests {

    // Exercise 1
    // One assertion that shows that the value of two whole objects is equal,
    // and another that indicates that it is not.
    @Test
    void testObjectEquality() {

        Person p1 = new Person("John", 30);
        Person p2 = new Person("John", 30);
        Person p3 = new Person("Anna", 25);

        // Objects equal by value
        assertThat(p1).isEqualTo(p2);

        // Objects not equal
        assertThat(p1).isNotEqualTo(p3);
    }
}
