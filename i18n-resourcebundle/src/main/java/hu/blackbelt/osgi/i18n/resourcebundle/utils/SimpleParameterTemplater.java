package hu.blackbelt.osgi.i18n.resourcebundle.utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class SimpleParameterTemplater {

    private static final Pattern PLACEHOLDER = Pattern.compile("\\{(0|[1-9]\\d{0,3})}");

    private SimpleParameterTemplater() {
    }

    public static String generateAutoTemplate(String prefix, Object...args) {
        String template = prefix;
        if (args != null) {
            for (int i = 0; i < args.length; i++) {
                template = template + " {" + i + "}";
            }
        }
        return template;
    }

    /** Replaces {0}, {1}, ... with the parameters, exactly as they are. A placeholder without a parameter stays. */
    public static String templateMessage(String template, Object...args) {
        if (args == null) {
            return template;
        }
        // one pass, so that a placeholder in a parameter is not replaced
        Matcher placeholder = PLACEHOLDER.matcher(template);
        StringBuffer message = new StringBuffer();
        while (placeholder.find()) {
            int index = Integer.parseInt(placeholder.group(1));
            placeholder.appendReplacement(message, Matcher.quoteReplacement(index < args.length ? "" + args[index] : placeholder.group()));
        }
        return placeholder.appendTail(message).toString();
    }

}
