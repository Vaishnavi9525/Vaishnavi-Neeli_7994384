import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

class HttpClientApi {
    public static void main(String[] args) {

        try {

            // Create HttpClient
            HttpClient client = HttpClient.newHttpClient();

            // Create HttpRequest
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://api.github.com/users/octocat"))
                    .GET()
                    .build();

            // Send request and get response
            HttpResponse<String> response =
                    client.send(request,
                            HttpResponse.BodyHandlers.ofString());

            // Print status code
            System.out.println("Response Status Code: "
                    + response.statusCode());

            // Print response body
            System.out.println("\nResponse Body:");
            System.out.println(response.body());

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}
