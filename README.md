# Demo Web Shop - Automatización de pruebas

Framework de automatización E2E para [Demo Web Shop](https://demowebshop.tricentis.com/), construido con **Serenity BDD** (patrón Screenplay), **Cucumber** y **JUnit 5**, sobre **Gradle**.

Cubre dos escenarios definidos en [DemoWebShop.feature](src/test/resources/features/DemoWebShop.feature):

- Registro de un nuevo usuario.
- Compra exitosa de un producto pagando con tarjeta de crédito.

## Requisitos previos

- **Java 17** instalado y configurado (`JAVA_HOME` apuntando a un JDK 17).
- **Google Chrome** instalado (el proyecto usa `autodriver = true`, así que Serenity descarga el ChromeDriver compatible automáticamente).
- No es necesario instalar Gradle: el proyecto incluye el wrapper (`gradlew` / `gradlew.bat`).

## Estructura del proyecto

```
src/main/java/com/demowebshop/
├── tasks/            Acciones de negocio (Screenplay Tasks), separadas en register/ y purchase/
├── questions/         Verificaciones (Screenplay Questions), separadas en register/ y purchase/
├── userinterfaces/    Locators de cada página, separados en register/ y purchase/
├── interactions/       Interacciones custom de bajo nivel
└── utils/              Constantes, mensajes de confirmación y generador de datos aleatorios (Faker)

src/test/java/com/demowebshop/
├── stepdefinitions/    Step definitions de Cucumber
├── hooks/               Setup/cleanup del actor (PrepareStage)
└── runners/             Runner de JUnit5 + Cucumber (DemoWebShopRunner) y sus constantes

src/test/resources/
├── features/            Archivos .feature (Gherkin)
└── serenity.conf         Configuración de WebDriver y ambientes (dev/qa)
```

## Ejecutar desde consola

### Ejecución estándar (ambiente QA por defecto)

En Windows (PowerShell o CMD):
```
./gradlew.bat test
```

Esto corre `clean`, `test`, `aggregate` y genera los reportes de Serenity (tareas encadenadas por defecto en `build.gradle`). El ambiente `qa` se aplica automáticamente porque `gradle.properties` define `systemProp.environment=qa`, que Gradle inyecta como system property en cada ejecución (incluida la JVM de test, vía `systemProperties System.getProperties()` en `build.gradle`).

> Nota: el `default = qa` dentro del bloque `environments {}` de `serenity.conf` **no** selecciona el ambiente activo por sí solo — solo define qué sub-bloque de propiedades usar una vez que el ambiente ya está determinado. Quien realmente decide el ambiente activo es la property de sistema `environment` (la de `gradle.properties` o un `-Denvironment` explícito).

### Ejecución indicando explícitamente otro ambiente

Puedes sobreescribir el ambiente por defecto pasando `-Denvironment` en la línea de comandos (tiene prioridad sobre lo definido en `gradle.properties`):

```
./gradlew.bat test -Denvironment=dev
```

### Ejecutar solo el runner del proyecto

```
gradlew.bat test --tests "com.demowebshop.runners.DemoWebShopRunner" -Denvironment=qa
```

## Ejecutar desde IntelliJ

El comportamiento depende de la configuración **Settings → Build, Execution, Deployment → Build Tools → Gradle → "Run tests using"**:

### Si está en "Gradle" (delegado a Gradle)

IntelliJ ejecuta internamente `gradle test` al darle Run al runner, así que hereda `systemProp.environment=qa` de `gradle.properties` igual que desde consola — no necesitas hacer nada extra.

### Si está en "IntelliJ IDEA" (runner nativo del IDE)

En este modo, IntelliJ lanza el JVM de test directamente sin pasar por Gradle, así que **no** hereda `gradle.properties` — hay que indicar el ambiente manualmente:

1. Corre `DemoWebShopRunner` una vez desde el IDE para que se genere la configuración de ejecución.
2. Ve a **Run → Edit Configurations...**
3. Selecciona la configuración generada para `DemoWebShopRunner`.
4. En **VM options** agrega:
   ```
   -Denvironment=qa
   ```
   (si el campo no está visible, haz clic en "Modify options" → "Add VM options").
5. Aplica los cambios y vuelve a ejecutar.

> Tip: puedes duplicar esta configuración para tener una por ambiente (ej. "DemoWebShopRunner - QA", "DemoWebShopRunner - Dev") y elegir cuál correr desde el dropdown de configuraciones del IDE.

## Reportes

Al finalizar la ejecución, los reportes de Serenity quedan disponibles en:

- Reporte de una sola página: `target/site/serenity/serenity-summary.html`
- Reporte completo (SPA): `target/site/serenity/navigator/index.html`

Además, cada corrida se archiva automáticamente en `history/reports-<timestamp>/` (se conservan las últimas 5 corridas).

## Configuración de ambientes

El bloque `environments` en `serenity.conf` permite tener distintos valores por ambiente (por ejemplo, credenciales de login). Ejemplo actual:

```hocon
environments {
  default = qa
  qa {
    login.username = "te3st31@test.com"
    login.password = "Test123"
  }
}
```

El ambiente **activo** en cada ejecución lo determina exclusivamente la property de sistema `environment` — no el `default` de este bloque (ese `default` solo indica qué sub-bloque usar una vez que el ambiente ya fue determinado). Por eso `environment=qa` está fijado en [gradle.properties](gradle.properties) como `systemProp.environment=qa`, para que quede como comportamiento por defecto al correr desde consola/Gradle.

Para agregar un nuevo ambiente (ej. `dev`), añade un bloque similar con sus propios valores y corre con `-Denvironment=dev` (sobreescribe el default de `gradle.properties` solo para esa ejecución).
