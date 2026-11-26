import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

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
        if(!book.values().contains(number)){
            return null;
        }

        Optional<Map.Entry<String, String>> entry = book.entrySet().stream()
                .filter((e) -> e.getValue().equals(number))
                .findFirst();
        if(!entry.isPresent()){
            return null;
        }else{
            return entry.get().getKey();
        }
    }

    public String findByName(String name){
        return book.get(name);
    }
}
