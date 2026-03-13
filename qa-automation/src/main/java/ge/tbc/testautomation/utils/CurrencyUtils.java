package ge.tbc.testautomation.utils;

public class CurrencyUtils {
    public static double parseMoney(String value) {

        value = value.replace("GEL", "")
                .replace(",", "")
                .replace("\u00A0", "")
                .trim();

        return Double.parseDouble(value);
    }
}
