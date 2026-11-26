import java.util.HashMap;
import java.util.Map;

public class PhoneBook {
    Map<String, String> book = new HashMap<>();

    public int add(String name, String number){
        String contact = book.get(name);
        if(contact == null){
            book.put(name, number);
            return 1;
        }

        return 0;
    }

    public String findByNumber(String number){
        return null;
    }
}
