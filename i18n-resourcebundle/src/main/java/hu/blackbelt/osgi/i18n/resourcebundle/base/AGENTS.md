# AGENTS.md — `i18n-resourcebundle/src/main/java/hu/blackbelt/osgi/i18n/resourcebundle/base`

Dynamic-proxy handler that turns interface method calls into localized messages.

| File | Purpose |
| --- | --- |
| `InterfaceMessageTemplaterInvocationHandler.java` | `InvocationHandler` for message interfaces. A non-`String` return type makes `invoke` return an error string, so calling a proxy method of such a type (also hashCode) throws ClassCastException. `getAnnotations` compares `getClass()` of both sides and never matches. Resolves by method name, or by the key argument for `MessageByKey` methods. |
