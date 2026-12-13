package kozhissery;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.google.gson.JsonParser;

public class Quote {
    // had some help on this function
    private static String fetchRaw() throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create("https://zenquotes.io/api/random")).build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }

    public static String whoIsJason() {
        try {
            String rawResponse = fetchRaw();

            String quote = JsonParser.parseString(rawResponse).getAsJsonArray().get(0).getAsJsonObject().get("q")
                    .getAsString();

            return quote;

        } catch (Exception error) {
            System.err.println(error);

            return "Error";
        }
    }

}