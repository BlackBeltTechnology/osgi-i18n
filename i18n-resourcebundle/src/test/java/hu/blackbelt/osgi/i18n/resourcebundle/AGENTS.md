# AGENTS.md — `i18n-resourcebundle/src/test/java/hu/blackbelt/osgi/i18n/resourcebundle`

Unit tests for the resourcebundle i18n service implementations.

| File | Purpose |
| --- | --- |
| `EnumI18nServiceImplTest.java` | JUnit 4 test of `EnumI18nServiceImpl` with Hungarian and English output, switched through a mocked `LocaleProvider`. Asserts `getMessageForEnum` values for `EnumMessage`. Uses `@InjectMocks` on the service. |
| `I18nServiceImplTest.java` | JUnit 4 test of `I18nServiceImpl` proxies for `FooMessages`: locale switching, parameter values not interpreted, and a non-OSGi subclass that overrides `publish`. `setUp` calls `MockitoAnnotations.initMocks`. |
