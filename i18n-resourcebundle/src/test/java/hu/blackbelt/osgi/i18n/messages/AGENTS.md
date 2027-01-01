# AGENTS.md — `i18n-resourcebundle/src/test/java/hu/blackbelt/osgi/i18n/messages`

Test message types used by the resourcebundle tests.

| File | Purpose |
| --- | --- |
| `EnumMessage.java` | Test enum with `TEST1`, `TEST2` and `TEST3`. The test EnumI18nServiceImplTest resolves its messages. |
| `FooMessages.java` | Test interface covering parameter types (`test_byte`, `test_Integer`, `test_char` and others), `@Message` and `@MessageByKey`. `test_undefined_3param` has no property, so it uses the auto template. |
