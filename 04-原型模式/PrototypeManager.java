import java.util.Hashtable;

public class PrototypeManager {
    private Hashtable<String, Prototype> prototypeTable = new Hashtable<>();

    public void add(String key, Prototype prototype) {
        prototypeTable.put(key, prototype);
    }

    public Prototype get(String key) {
        Prototype prototype = prototypeTable.get(key);
        return prototype.clone();
    }
}
