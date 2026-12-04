package info.hccis.student.util;

import com.google.gson.Gson;
import info.hccis.model.jpa.ValorantMatch;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

/**
 * Methods used to call the Valorant REST services (GET, POST, PUT, DELETE).
 * Based on the class example (BJM) and changed for the Valorant api.
 *
 * @author bjmaclean, Prabin Bhomjan
 * @since Nov 17, 2017 (updated 20261204)
 */
public class UtilityRest {

    /**
     * This method will call the rest web service and give back the json
     *
     * @author BJM
     * @since 20171117
     */
    public static String getJsonFromRest(String urlString) {

        String content = "";
        try {

            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept", "application/json");

            if (conn.getResponseCode() == 204) {
                System.out.println("No data found");
            } else if (conn.getResponseCode() != 200) {
                throw new RuntimeException("Failed : HTTP error code : "
                        + conn.getResponseCode());
            }

            BufferedReader br = new BufferedReader(new InputStreamReader(
                    (conn.getInputStream())));

            String output;

            while ((output = br.readLine()) != null) {
                content += output;
            }

            conn.disconnect();
        } catch (MalformedURLException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return content;
    }

    /**
     * This method will call the post service to add an object.
     *
     * @author BJM
     * @since 20161115
     */
    public static Object addUsingRest(String urlIn, Object objectIn) {

        Gson gson = new Gson();

        //************************************
        //convert the match to a json string
        //************************************
        String temp = gson.toJson(objectIn);

        Object objectReturned = null;
        try {

            URL url = new URL(urlIn);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setDoOutput(true);
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json;charset=utf-8");

            //Write the bytes of json to the output stream for the connection.
            OutputStream os = conn.getOutputStream();
            os.write(temp.getBytes());
            os.flush();

            if (conn.getResponseCode() != HttpURLConnection.HTTP_CREATED
                    && conn.getResponseCode() != HttpURLConnection.HTTP_OK) {
                System.out.println("Failed : HTTP error code : "
                        + conn.getResponseCode() + " "
                        + conn.getResponseMessage());
            } else {

                BufferedReader br = new BufferedReader(new InputStreamReader(
                        (conn.getInputStream())));

                String output;
                String content = "";
                while ((output = br.readLine()) != null) {
                    content += output;
                }
                objectReturned = gson.fromJson(content, objectIn.getClass());
            }
            conn.disconnect();
        } catch (MalformedURLException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return objectReturned;
    }

    /**
     * This method will call the put service to update a match.
     *
     * @author BJM
     * @since 20161115
     */
    public static ValorantMatch updateUsingRest(String urlIn, ValorantMatch valorantMatch) {

        Gson gson = new Gson();

        //************************************
        //convert the match to a json string
        //************************************
        String temp = gson.toJson(valorantMatch);
        ValorantMatch valorantMatchReturned = null;
        try {

            URL url = new URL(urlIn);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setDoOutput(true);
            conn.setRequestMethod("PUT");
            conn.setRequestProperty("Content-Type", "application/json;charset=utf-8");

            //Write the bytes of json to the output stream for the connection.
            OutputStream os = conn.getOutputStream();
            os.write(temp.getBytes());
            os.flush();

            int responseCode = conn.getResponseCode();
            if (responseCode != HttpURLConnection.HTTP_OK) {
                System.out.println("Failed : HTTP error code : "
                        + responseCode + " "
                        + conn.getResponseMessage());
            } else {

                BufferedReader br = new BufferedReader(new InputStreamReader(
                        (conn.getInputStream())));

                String output;
                String content = "";
                while ((output = br.readLine()) != null) {
                    content += output;
                }
                valorantMatchReturned = gson.fromJson(content, ValorantMatch.class);
                System.out.println("Success : Updated match (" + valorantMatchReturned.getMatchId() + ")\n");
            }
            conn.disconnect();
        } catch (MalformedURLException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return valorantMatchReturned;
    }

    /**
     * This method will call the delete service to remove a match.
     *
     * @author BJM
     * @since 20251117
     */
    public static void deleteUsingRest(String urlIn, int id) {
        try {

            URL url = new URL(urlIn + "/" + id);
            System.out.println(url);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("DELETE");

            //The service returns 204 when deleted and 404 when the id is not found.
            int responseCode = conn.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_NO_CONTENT
                    || responseCode == HttpURLConnection.HTTP_OK) {
                System.out.println("Success : deleted match (" + id + ")\n");
            } else if (responseCode == HttpURLConnection.HTTP_NOT_FOUND) {
                System.out.println("No match found with id " + id);
            } else {
                System.out.println("Failed : HTTP error code : "
                        + responseCode + " "
                        + conn.getResponseMessage());
            }
            conn.disconnect();
        } catch (MalformedURLException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}