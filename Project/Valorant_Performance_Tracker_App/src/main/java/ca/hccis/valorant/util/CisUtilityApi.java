package ca.hccis.valorant.util;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

/**
 * Connects to a web service (API) and gives back the json it returns.
 *
 * Based on the class example (UtilityRest / CisUtilityNetwork) but uses
 * java.net.http.HttpClient, since the URL(String) constructor used in the
 * class example is deprecated.
 *
 * @author Prabin Bhomjan
 * @since 20261206
 */
public class CisUtilityApi {

    private static final HttpClient CLIENT = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(15))
            .followRedirects(HttpClient.Redirect.NORMAL)
            .build();

    /**
     * Calls the api with a GET request and returns the json body.
     *
     * @param urlString full url of the api endpoint
     * @return the json returned, or null if the call failed
     */
    public static String getJsonFromApi(String urlString) {

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(urlString))
                .header("Accept", "application/json")
                .timeout(Duration.ofSeconds(30))
                .GET()
                .build();

        try {
            HttpResponse<String> response =
                    CLIENT.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                System.out.println("API error - HTTP status code: "
                        + response.statusCode());
                return null;
            }

            return response.body();

        } catch (IOException e) {
            System.out.println("Could not connect to the API: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("API call was interrupted.");
        }

        return null;
    }
}