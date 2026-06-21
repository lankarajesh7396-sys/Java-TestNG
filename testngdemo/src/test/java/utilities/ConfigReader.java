package utilities;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private Properties prop;

    public ConfigReader() {

        prop = new Properties();

        try {

            InputStream input =
                    getClass().getClassLoader()
                              .getResourceAsStream(
                                      "config/config.properties");

            if (input == null) {
                throw new RuntimeException(
                        "config.properties not found");
            }

            prop.load(input);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public String getProperty(String key) {

        return prop.getProperty(key);
    }
}