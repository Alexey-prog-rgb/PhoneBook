
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PhoneBookTest {
    @Test
    public void addTest() {
        // arrange
        PhoneBook phoneBook = new PhoneBook();
        // act
        int actual = phoneBook.add("John Doe", "+380501234567");
        int expected = 1;
        // assert
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void findByNumberTest() {
        // arrange
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("John Doe", "+380501234567");
        phoneBook.add("Mike Tiyson", "+50501234567");

        // act
        String actual = phoneBook.findByNumber("+50501234567");
        String expected = "Mike Tiyson";

        // assert
        System.out.println(expected);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void findByNameTest() {
        // arrange
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("John Doe", "+380501234567");
        phoneBook.add("Mike Tiyson", "+50501234567");
        phoneBook.add("Andy Smith", "+380501234567");

        // act
        String actual = phoneBook.findByName("Mike Tiyson");
        String expected = "+50501234567";

        // assert
        System.out.println(expected);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void printAllNamesTest() {
        // arrange
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("John Doe", "+380501234567");
        phoneBook.add("Mike Tiyson", "+50501234567");
        phoneBook.add("Andy Smith", "+380501234567");

        // act
        phoneBook.printAllNames();

        // assert
    }
}
