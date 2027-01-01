# AGENTS.md — `i18n-resourcebundle/src/main/java/hu/blackbelt/osgi/i18n/resourcebundle/base`

Dynamic-proxy handler that turns interface method calls into localized messages.

| File | Purpose |
| --- | --- |
| `InterfaceMessageTemplaterInvocationHandler.java` | `InvocationHandler` for message interfaces. A non-`String` return type gives an error string, not an exception. `getAnnotation` and `getAnnotations` compare against `Class` objects, so `getAnnotations` never matches. Resolves by method name, or by the key argument for `MessageByKey` methods. |
