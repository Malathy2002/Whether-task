import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;
import org.json.JSONObject;

public class Weather {

    // Method to capitalize first letter of each word
    public static String capitalize(String str) {
        String[] words = str.split(" ");
        StringBuilder capitalized = new StringBuilder();
        for (String word : words) {
            if (word.length() > 0) {
                capitalized.append(Character.toUpperCase(word.charAt(0)))
                           .append(word.substring(1))
                           .append(" ");
            }
        }
        return capitalized.toString().trim();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter City: ");
        String city = sc.nextLine();
        sc.close();

        String apiKey = "214f07484440e5fb7569feb2dcc9b67d"; // Replace with your API key
        String urlString = "https://api.openweathermap.org/data/2.5/weather?q=" + city + "&appid=" + apiKey + "&units=metric";

        try {
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String inputLine;
            StringBuilder response = new StringBuilder();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            // Parse JSON data
            JSONObject obj = new JSONObject(response.toString());
            JSONObject main = obj.getJSONObject("main");
            double temp = main.getDouble("temp");
            int humidity = main.getInt("humidity");
            String condition = obj.getJSONArray("weather").getJSONObject(0).getString("description");

            // Determine emoji based on condition
            String emoji = "☁"; // Default cloud
            if (condition.contains("rain")) emoji = "🌧";
            else if (condition.contains("clear")) emoji = "()";
            else if (condition.contains("cloud")) emoji = "☁";
            else if (condition.contains("snow")) emoji = "❄";

            // Display weather details
            System.out.println("\n" + emoji + " " + city.toUpperCase() + " WEATHER");
            System.out.println("-----------------------------");
            System.out.println("Temperature : " + temp + " °C");
            System.out.println("Humidity    : " + humidity + " %");
            System.out.println("Condition   : " + capitalize(condition));
            System.out.println("-----------------------------");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
