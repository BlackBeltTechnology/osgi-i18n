package hu.blackbelt.osgi.i18n.resourcebundle.utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class SimpleParameterTemplater {

    private static final Pattern PLACEHOLDER = Pattern.compile("\\{(\\d{1,4})}");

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
        return PLACEHOLDER.matcher(template).replaceAll(placeholder -> {
            int index = Integer.parseInt(placeholder.group(1));
            return Matcher.quoteReplacement(index < args.length ? "" + args[index] : placeholder.group());
        });
    }

}
