import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;

import com.google.gson.Gson;

public class ResponseManager {

    private Map<String, String> responses;

    public ResponseManager() {

        try {

            Gson gson = new Gson();

            FileReader reader =
                    new FileReader("data/responses.json");

            responses = gson.fromJson(reader, HashMap.class);

            reader.close();

        }
        catch (Exception e) {

            e.printStackTrace();

            responses = new HashMap<>();
        }
    }

    public String getResponse(String keyword) {

        return responses.getOrDefault(
                keyword,
                responses.get("default")
        );
    }
}