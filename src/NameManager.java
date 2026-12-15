import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Manages a collection of names and provides operations to add, print, 
 * and filter them based on character length.
 */
public class NameManager {

    // Stores a list of String type elements
    private List<String> names = new ArrayList<String>();

   
    public void addName(String name) {
        names.add(name);
    }

    
    public void printNames() {
        for (String name : names) {
            System.out.println(name);
        }
        System.out.println(); // Blank line for readability
    }

    
    public void removeLongNames() {
        Iterator<String> iterator = names.iterator();
        
        while (iterator.hasNext()) {
            String currentName = iterator.next();
            if (currentName.length() > 15) {
                // Safely remove the current element using the iterator
                iterator.remove();
            }
        }
    }
}
