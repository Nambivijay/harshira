import java.nio.file.Files;
import java.nio.file.Paths;
import org.json.JSONObject;

public class ReadJSON {
    public static void main(String[] args) {
        try {
            // Read JSON file
            String content = new String(Files.readAllBytes(Paths.get("input.json")));

            // Convert to JSONObject
            JSONObject obj = new JSONObject(content);

            // Access "keys" object
            JSONObject keys = obj.getJSONObject("keys");
            System.out.println("n = " + keys.getInt("n"));
            System.out.println("k = " + keys.getInt("k"));

            System.out.println("\nOther Values:");

            // Loop through remaining keys
            for (String key : obj.keySet()) {
                if (!key.equals("keys")) {
                    JSONObject item = obj.getJSONObject(key);

                    String base = item.getString("base");
                    String value = item.getString("value");

                    System.out.println("Key " + key +
                            " -> Base: " + base +
                            ", Value: " + value);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}