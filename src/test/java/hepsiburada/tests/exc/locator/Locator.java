package hepsiburada.tests.exc.locator;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.openqa.selenium.By;

import java.io.InputStream;

public class Locator {

    private static JsonNode locators;

    static {
        try {
            ObjectMapper mapper = new ObjectMapper();

            InputStream inputStream = Locator.class.getClassLoader().getResourceAsStream("locators.json");

            locators = mapper.readTree(inputStream);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static By get(String page, String locatorName) {

        String locator = locators.get(page).get(locatorName).asText();

        if (locator.startsWith("id=")) {
            return By.id(locator.substring(3));
        }

        if (locator.startsWith("css=")) {
            return By.cssSelector(locator.substring(4));
        }

        if (locator.startsWith("class=")) {
            return By.className(locator.substring(6));
        }

        throw new RuntimeException("Bilinmeyen locator tipi: " + locator);
    }
}