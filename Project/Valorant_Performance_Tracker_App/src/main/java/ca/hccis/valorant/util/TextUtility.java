package ca.hccis.valorant.util;

/**
 * Cleans up text that comes back from the Valorant API so it reads well
 * on the console.
 *
 * @author Prabin Bhomjan
 * @since 20261206
 */
public class TextUtility {

    /**
     * Ability descriptions contain game markup such as
     * "&lt;whitebold&gt;Wingman&lt;/&gt;" and Windows line breaks. This removes
     * the markup tags and joins the lines.
     *
     * @param text text from the api (can be null)
     * @return the cleaned text, or "N/A" when there is none
     */
    public static String cleanText(String text) {

        if (text == null || text.isBlank()) {
            return "N/A";
        }

        return text.replaceAll("<[^>]*>", "")
                .replaceAll("\\s*\\r?\\n\\s*", " ")
                .trim();
    }

    /**
     * Some values are Unreal Engine enum names such as
     * "EEquippableCategory::Rifle". This keeps only the part after the "::"
     * and splits camel case ("SemiAutomatic" becomes "Semi Automatic").
     *
     * @param value value from the api (can be null)
     * @return a readable value, or "None" when there is none
     */
    public static String formatEnum(String value) {

        if (value == null || value.isBlank()) {
            return "None";
        }

        int index = value.lastIndexOf("::");
        String result = index >= 0 ? value.substring(index + 2) : value;

        return result.replaceAll("([a-z])([A-Z])", "$1 $2");
    }

    /**
     * Wraps a long line of text so it fits nicely in the console.
     *
     * @param text   the text to wrap
     * @param width  maximum characters per line
     * @param indent spaces to put at the start of each new line
     * @return the wrapped text
     */
    public static String wrap(String text, int width, String indent) {

        StringBuilder result = new StringBuilder();
        int lineLength = 0;

        for (String word : text.split(" ")) {

            if (lineLength + word.length() > width && lineLength > 0) {
                result.append(System.lineSeparator()).append(indent);
                lineLength = 0;
            } else if (lineLength > 0) {
                result.append(" ");
                lineLength++;
            }

            result.append(word);
            lineLength += word.length();
        }

        return result.toString();
    }
}