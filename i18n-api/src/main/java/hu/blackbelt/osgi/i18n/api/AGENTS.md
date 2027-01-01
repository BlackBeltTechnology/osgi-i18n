# AGENTS.md — `i18n-api/src/main/java/hu/blackbelt/osgi/i18n/api`

Public i18n API: service interfaces, the SPI for locales and streams, and the annotations that map interface methods to message keys.

| File | Purpose |
| --- | --- |
| `EnumI18nService.java` | Enum i18n API: `register` overloads by `Class` or by class name with a `ClassLoader`, `unregister(Class)`, and `getMessageForEnum(Enum, Object...)`. The Javadoc of `unregister` has the typo "Enm". |
| `I18nService.java` | Proxy-based i18n API: `register(Class)` and `register(Class, Supplier<Locale>)` return a proxy of the interface. `format` and `getTemplate` return null when the key is not found. |
| `LocaleProvider.java` | Single-method SPI `Optional<Locale> getLocale()`. The i18n service impls inject it as an optional reference. |
| `Message.java` | Method annotation with `value()` (default template) and `key()` (message key to look up). A non-empty `key()` replaces `value()` with the lookup result, even when that result is null. |
| `MessageByEnum.java` | Marker annotation with no members. Its Javadoc is copied from `MessageByKey` and describes a `String` key and `Object[]` arguments. |
| `MessageByKey.java` | Marker annotation: the method takes `String key` and `Object[]` parameters, and the key argument is resolved instead of the method name. A single argument or wrong argument types return an error string; a method without parameters throws NullPointerException. |
| `MessageResolver.java` | Interface `String get(String key)`, returns a template or null. The Javadoc says the locale is chosen by the owner of the resolver. |
| `MessageStreamLoader.java` | SPI `InputStream load(String name)`. The contract does not say what happens when the resource is missing. The class LocalePropertiesFileLoader checks the result for null. |
