# Civic G8 Smart Cockpit

1. Abra a pasta no Android Studio (Koala ou mais novo) e aguarde a sincronização do Gradle.
2. Conecte o aparelho (Android 7+), pareie o adaptador ELM327 via Bluetooth no Android e execute o app (**Run**).
3. Sem OBD conectado, o aplicativo funciona em modo de demonstração.
4. Para definir como tela inicial da multimídia: **Configurações > Apps > App padrão de início**.

## Pendências
* `FmTuner` (`Data.kt`) depende da API da multimídia **V7.52BT**.
* A abertura do **Android Auto** é feita por meio do aplicativo instalado no sistema.
