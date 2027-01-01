# AGENTS.md — `i18n-api/src/main/java/hu/blackbelt/osgi/i18n/util`

Locale parsing helper shared by the i18n API and its implementations.

| File | Purpose |
| --- | --- |
| `I18NUtil.java` | Final class with `getLocaleFromBCP47(String)`. Returns `null` for `null` input or when the string contains `_`. Otherwise takes the part before `;` and passes it to `Locale.forLanguageTag`. |
