
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PhoneBookTest {
    @Test
    public void addTst() {
        // arrange
        PhoneBook phoneBook = new PhoneBook();
        // act
        int actual = phoneBook.add("John Doe", "+380501234567");
        int expected = 1;
        // assert
        Assertions.assertEquals(expected, actual);
    }

}
