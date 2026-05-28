# Serenity BDD — OpenCart Enterprise Automation Framework

Framework de automatizacion QA enfocado en el flujo web de compra de OpenCart, construido con **Java + Serenity BDD + Screenplay Pattern**.

---

## Tecnologías

| Tecnología           | Versión  | Uso                                  |
|----------------------|----------|--------------------------------------|
| Java                 | 17       | Lenguaje base                        |
| Serenity BDD         | 4.2.34   | Orquestador + Reportes               |
| Screenplay Pattern   | 4.2.34   | Arquitectura de actores              |
| Cucumber             | 7.15.0   | BDD / Gherkin                        |
| Gradle               | 8.5      | Build tool                           |
| Chrome WebDriver     | auto     | Automatización web (Serenity auto-dl)|

---

## Estructura del proyecto

```text
src/test/java/com/danny/automation/
├── models/             # POJOs de datos de negocio
├── tasks/
│   └── web/            # Tasks de interfaz web (Screenplay)
├── questions/
│   └── web/            # Questions UI
├── ui/
│   └── pages/          # UI Targets por página
├── stepdefinitions/    # Hooks y WebPurchaseStepDefinitions
└── runners/            # JUnit Runner web (WebUIRunner)

src/test/resources/
├── features/
│   └── web/            # ui_purchase.feature
├── serenity.conf       # Configuración Serenity
└── cucumber.properties # Configuración Cucumber
```

---

## Ejecución

El framework se puede ejecutar de manera diferente dependiendo del sistema operativo y de la terminal utilizada.

### 1. macOS / Linux (Bash / Zsh)

```bash
# Ejecutar todos los tests
./gradlew test

# Ejecutar filtrando por tags (ej. solo UI)
./gradlew test -Dcucumber.filter.tags="@ui"

# Ejecutar un runner específico
./gradlew test --tests "com.danny.automation.runners.WebUIRunner"

# Ejecutar en modo Headless (CI)
./gradlew test \
  -Dcucumber.filter.tags="@ui" \
  -Dchrome.switches="--no-sandbox,--disable-dev-shm-usage,--disable-gpu,--headless=new"
```

### 2. Windows (PowerShell)

> [!IMPORTANT]
> En PowerShell de Windows, es obligatorio envolver el argumento `-D` completo entre comillas dobles debido a la manera en que PowerShell parsea los símbolos como el `@` y caracteres especiales de variables de entorno de Java.

```powershell
# Ejecutar todos los tests
./gradlew test

# Ejecutar filtrando por tags (con comillas dobles sobre todo el parámetro -D)
./gradlew test "-Dcucumber.filter.tags=@ui"

# Ejecutar un runner específico
./gradlew test --tests "com.danny.automation.runners.WebUIRunner"

# Ejecutar en modo Headless (CI) (con comillas dobles en los parámetros -D)
./gradlew test `
  "-Dcucumber.filter.tags=@ui" `
  "-Dchrome.switches=--no-sandbox,--disable-dev-shm-usage,--disable-gpu,--headless=new"
```

---

## Robustez del Flujo de Compra (Checkout)

El framework incluye una lógica de sincronización y control de flujo dinámica para adaptarse a las variaciones del Checkout de OpenCart:

- **Omisión de Pasos de Envío**: Si la dirección de envío coincide con la de facturación, o si los productos agregados no requieren envío físico (como el MacBook solo), OpenCart oculta o elimina las secciones "Step 3: Delivery Details" y "Step 4: Delivery Method".
- **Condiciones Esperadas Dinámicas (`ExpectedConditions.or`)**: Los steps en `WebPurchaseStepDefinitions` esperan concurrentemente a que el botón del paso esperado *o* el botón del siguiente paso disponible (como `button-payment-method`) sea interactuable. Si se detecta una omisión, el step correspondiente se salta automáticamente de manera limpia y sin lanzar excepciones de timeout.

---

## Tags disponibles

| Tag          | Descripción                              |
|--------------|------------------------------------------|
| `@ui`        | Pruebas de interfaz web (E2E)            |

Actualmente el proyecto fue depurado para conservar unicamente el flujo web activo.

---

## Reportes y Métricas

El proyecto genera reportes Serenity consolidados. Se ha configurado para actualizarse automáticamente en cada ejecución:

- **Actualización Automática**: El parámetro `sourceDirectory` de Serenity en `build.gradle` está mapeado a `target/serenity-reports`. Cada vez que se corren las pruebas, las métricas del reporte HTML (`index.html`) se regeneran completamente en base a los últimos resultados obtenidos.
- **Limpieza de Historial**: Para asegurar reportes limpios libres de ejecuciones antiguas huérfanas, puedes ejecutar:
  ```bash
  ./gradlew clean test
  ```

El reporte final consolidado de Serenity se genera en:
`target/serenity-reports/index.html`

---

## Principios aplicados

- **Screenplay Pattern**: Actor → Task → Interaction → Question
- **Single Responsibility**: cada clase hace una sola cosa
- **Open/Closed**: extensible sin modificar código existente
- **Dependency Inversion**: Tasks dependen de Models, no de valores hard-coded
- **DRY**: el proyecto conserva solo las clases necesarias para la suite web actual
- **High Cohesion**: packages agrupados por responsabilidad funcional
- **Low Coupling**: Abilities, Tasks y Questions son independientes entre sí
