import org.example.ArcadeData;
import org.example.SpaceInvadersRecords;
import org.example.galagaRecords;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;


public class AssertionTests {

    // Exercise 1
    // One assertion that shows that the value of two whole objects is equal,
    // and another that indicates that it is not.
    @Test
    void testObjectEquality() {

        SpaceInvadersRecords p1 = new SpaceInvadersRecords("Ram", 30);
        SpaceInvadersRecords p2 = new SpaceInvadersRecords("Ram", 30);
        SpaceInvadersRecords p3 = new SpaceInvadersRecords("Ana", 25);

        assertThat(p1).isEqualTo(p2);
        assertThat(p1).isNotEqualTo(p3);
    }

    // Exercise 2
    //One assertion that shows that the reference to one object is the same as another,
    // and another that indicates that it is different.
    @Test
    void testObjectReference() {

        SpaceInvadersRecords p1 = new SpaceInvadersRecords("Ram", 30);
        SpaceInvadersRecords differentReference = new SpaceInvadersRecords("Ram", 30);

        assertThat(p1).isSameAs(p1);
        assertThat(p1).isNotSameAs(differentReference);
    }

    // Exercise 3
    //An assertion indicating that two arrays of integers are identical.
    @Test
    void testArrayEquality() {

        int[] array1 = {1, 2, 3, 4};
        int[] array2 = {1, 2, 3, 4};

        assertThat(array1).containsExactly(array2);
    }

    // Exercise 4
    //Create a container arraylist of various types of objects (create them too).
    // Type an assertion to verify the order of the objects in the ArrayList as inserted.
    //
    // Now verify that the above list contains the objects in any order.
    // Verify that, in the previous list, one of the objects has been added only once.
    // Leave one of the items unadded, and verify that the list does not contain the latter.
    @Test
    void testArrayListContent() {

        SpaceInvadersRecords recordInvaders = new SpaceInvadersRecords("Ram", 30);
        galagaRecords recordGalaga = new galagaRecords("Jor", 40);
        String text = "Hello";
        Integer number = 10;

        List<Object> list = new ArrayList<>();

        list.add(recordInvaders);
        list.add(recordGalaga);
        list.add(text);
        list.add(number);

        assertThat(list).containsExactly(recordInvaders, recordGalaga, text, number);
        assertThat(list).containsExactlyInAnyOrder(recordInvaders, recordGalaga, text, number);
        assertThat(Collections.frequency(list, recordInvaders)).isEqualTo(1);
        galagaRecords recordGalaga1 = new galagaRecords("Pep", 50);
        assertThat(list).doesNotContain(recordGalaga1);
    }

    // Exercise 5
    // Create a map and verify that it contains one of the keys that you add.
    @Test
    void testMapContainsKey() {

        Map<String, Integer> map = new HashMap<>();
        map.put("A", 1);
        map.put("B", 2);

        assertThat(map).containsKey("A");
    }

    // Exercise 6
    // Provoke a ArrayIndexOutOfBoundsExceptionin any class.
    // Creates an assertion that validates that the exception is launched when appropriate.
    @Test
    void ArrayIndexOutOfBoundsExceptionInArcadeData() {

        SpaceInvadersRecords p1 = new SpaceInvadersRecords("Ram", 30);
        SpaceInvadersRecords p2 = new SpaceInvadersRecords("Ram", 30);
        SpaceInvadersRecords p3 = new SpaceInvadersRecords("Ana", 25);
        ArcadeData data = new ArcadeData(p1, p2, p3);

        assertThrows(IndexOutOfBoundsException.class, () -> data.getRecordByIndex(4));
    }

    // Exercise 7
    // Create an object Optionalempty. Write the correct assertion to verify that it is actually empty.
    @Test
    void testOptionalEmpty() {
        Optional<String> optional = Optional.empty();
        assertThat(optional).isEmpty();
    }
}
