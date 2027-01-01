# AGENTS.md — `i18n-resourcebundle/src/main/java/hu/blackbelt/osgi/i18n/resourcebundle`

OSGi implementations of the i18n API: the enum service and the proxy-based message service.

| File | Purpose |
| --- | --- |
| `EnumI18nServiceImpl.java` | Component implementing `EnumI18nService`, configured with `defaultLocale` (BCP47). `getMessageForEnum` falls back to the enum name plus ` {i}` placeholders when no message resolves. `register(String, ClassLoader)` uses the shared `localeSupplier` (`LocaleProvider` when present, else `defaultLocale`). |
| `I18nServiceImpl.java` | Component implementing `I18nService`. `register` builds a proxy with `InterfaceMessageTemplaterInvocationHandler` and publishes it through `publish`. `unregister` calls `withdraw.run()` without a null check, so an unknown class throws NullPointerException. `deactivate` clears `context` but does not withdraw registrations. |
