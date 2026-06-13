package weather.forecasting;

import java.util.Properties;
import java.io.FileInputStream;
import javax.swing.*;
import java.awt.*;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.json.JSONObject;

public class Weather extends JFrame {

    public Weather(String city) {

        setTitle("Weather Forecast");
        setSize(600, 500);
        setLayout(null);

        ImageIcon i1 = new ImageIcon(
                "C:\\Users\\saffa\\OneDrive\\Desktop\\WEATHER\\src\\image\\Cloudy_sky_(26171935906).jpg");

        Image i2 = i1.getImage().getScaledInstance(
                600,
                500,
                Image.SCALE_SMOOTH);

        ImageIcon i3 = new ImageIcon(i2);

        JLabel background = new JLabel(i3);
        background.setBounds(0, 0, 600, 500);
        background.setLayout(null);
        add(background);

        JPanel panel = new JPanel();
        panel.setBounds(80, 80, 440, 280);
        panel.setLayout(null);

        panel.setBackground(new Color(255, 255, 255, 220));

        background.add(panel);

        try {

                Properties prop = new Properties();
                prop.load(new FileInputStream("config.properties"));

                String apiKey = prop.getProperty("apiKey");

                String url =
                    "https://api.openweathermap.org/data/2.5/weather?q="
                            + city
                            + "&appid="
                            + apiKey
                            + "&units=metric";

            HttpClient client = HttpClient.newHttpClient();
           
            HttpRequest request =
                    HttpRequest.newBuilder()
                            .uri(new URI(url))
                            .GET()
                            .build();

            HttpResponse<String> response =
                    client.send(
                            request,
                            HttpResponse.BodyHandlers.ofString());

            JSONObject jsonObject =
                    new JSONObject(response.body());

            String cityName =
                    jsonObject.getString("name");

            JSONObject mainObject =
                    jsonObject.getJSONObject("main");

            String temp =
                    String.valueOf(
                            mainObject.getDouble("temp"));

            String humidity =
                    String.valueOf(
                            mainObject.getInt("humidity"));

            String description =
                    jsonObject
                            .getJSONArray("weather")
                            .getJSONObject(0)
                            .getString("description");

            JLabel heading =
                    new JLabel("Weather Report");

            heading.setBounds(120, 20, 250, 30);
            heading.setFont(
                    new Font(
                            "Arial",
                            Font.BOLD,
                            24));

            panel.add(heading);

            JLabel cityLabel =
                    new JLabel(
                            "City : " + cityName);

            cityLabel.setBounds(40, 80, 350, 25);
            cityLabel.setFont(
                    new Font(
                            "Arial",
                            Font.BOLD,
                            18));

            panel.add(cityLabel);

            JLabel tempLabel =
                    new JLabel(
                            "Temperature : "
                                    + temp
                                    + " °C");

            tempLabel.setBounds(40, 120, 350, 25);
            tempLabel.setFont(
                    new Font(
                            "Arial",
                            Font.BOLD,
                            18));

            panel.add(tempLabel);

            JLabel humidityLabel =
                    new JLabel(
                            "Humidity : "
                                    + humidity
                                    + "%");

            humidityLabel.setBounds(40, 160, 350, 25);
            humidityLabel.setFont(
                    new Font(
                            "Arial",
                            Font.BOLD,
                            18));

            panel.add(humidityLabel);

            JLabel weatherLabel =
                    new JLabel(
                            "Weather : "
                                    + description);

            weatherLabel.setBounds(40, 200, 350, 25);
            weatherLabel.setFont(
                    new Font(
                            "Arial",
                            Font.BOLD,
                            18));

            panel.add(weatherLabel);

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Error : " + e.getMessage());

            e.printStackTrace();
        }
       
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {

        String city =
                JOptionPane.showInputDialog(
                        null,
                        "Enter City Name");

        if (city != null && !city.trim().isEmpty()) {

            new Weather(city);
        }
    }
}