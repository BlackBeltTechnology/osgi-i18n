# AGENTS.md — `i18n-resourcebundle/src/main/java/hu/blackbelt/osgi/i18n/resourcebundle/utils`

Stream loaders, properties loading, locale parsing and placeholder substitution for the resourcebundle implementation.

| File | Purpose |
| --- | --- |
| `BundleMessageStreamLoader.java` | Loads message streams from an OSGi `Bundle` with `getEntry(name).openStream()`. A missing entry throws NullPointerException, which is not caught. The log call passes two arguments to a format with one placeholder. |
| `ClassLoaderBasedMessageStreamLoader.java` | Loads a resource by name: first from the given class loader, then the thread context loader, the loader of `ClassLoaderBasedMessageStreamLoader` itself and the system loader. Returns `null` when none finds it. |
| `I18N.java` | Creates message proxies without OSGi: the `create` overloads build a proxy over `ClassBasedPropertiesFileMessageResolver`. `toLocale` parses locale strings. In `create` the `key` is computed but unused, the `classLoader` and `bundle` parameters are ignored, and `createLocaleFromLang` ignores its second argument. |
| `LocalePropertiesFileLoader.java` | Loads `.properties` files for an interface and its super-interfaces, trying variant, country, language, then the plain base name. `properties.load` reads the stream and never closes it. |
| `SimpleParameterTemplater.java` | Replaces numbered placeholders with arguments in one pass, so parameter values are not scanned again. `generateAutoTemplate` builds the prefix followed by one placeholder per argument. Placeholders without a matching argument stay as written. |
