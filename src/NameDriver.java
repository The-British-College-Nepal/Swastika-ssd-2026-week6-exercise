
public class NameDriver {

    public static void main(String[] args) {
        NameManager manager = new NameManager();

        manager.addName("M.Mickleson");
        manager.addName("Johnua Taylor Biggs");
        manager.addName("P.Smith");
        manager.addName("Peter Jonathan Smythton");
        manager.addName("P.Thompson");

        System.out.println("--- All Names ---");
        manager.printNames(); // Should print all 5 names

        manager.removeLongNames();

        System.out.println("--- After Removing Long Names (> 15 chars) ---");
        manager.printNames(); // Should print only M.Mickleson, P.Smith, and P.Thompson
    }
}
