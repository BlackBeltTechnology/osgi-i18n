# AGENTS.md — `i18n-resourcebundle/src/main/java/hu/blackbelt/osgi/i18n/resourcebundle/base/resolvers`

`MessageResolver` implementations that load properties files per locale and cache them.

| File | Purpose |
| --- | --- |
| `ClassAndRequestContextLocaleBasedMessageResolver.java` | Picks a `ClassBasedPropertiesFileMessageResolver` per `Locale` from a Guava `LoadingCache` (max `CACHE_SIZE` 500). The locale comes from `localeSupplier` on every `get`. `get` rethrows `ExecutionException` through `@SneakyThrows`. |
| `ClassBasedPropertiesFileMessageResolver.java` | Resolver over the properties of an interface, loaded by `LocalePropertiesFileLoader`. It asks the primary resolver first, and uses its own properties only when that result is null or empty. |
| `LocaleBasedMessageResolver.java` | Name-based counterpart of the class-based resolver. Caches `NameBasedPropertiesFileMessageResolver` per `Locale`. `get` logs every lookup at INFO (`-> {}, {}`), which is noisy on a hot path. |
| `NameBasedPropertiesFileMessageResolver.java` | Resolver for a properties file selected by name, without an interface. Same primary-first lookup as the class-based resolver. Its `properties` and `primaryMessageResolver` fields are `protected`. |
