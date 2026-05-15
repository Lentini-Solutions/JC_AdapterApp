# JC_ListApp

Aplicación Android de ejemplo construida con **Kotlin** y **Jetpack Compose** (Material 3). Su objetivo es servir como práctica y demostración del uso de componentes de lista, selectores y navegación básica por estado en Compose.

> **Nota:** Es un proyecto **educativo y no comercial**. Ver [LICENSE](./LICENSE).

---

## ¿Qué es y para qué sirve?

`JC_ListApp` es una pantalla única que muestra dos tipos de listas alternables mediante un selector de segmentos:

- **Comidas** — Lista "avanzada" con imagen (cargada por red con Glide), título, descripción, autor y un ícono de acción. Al tocar un ítem se muestra un `Toast` con el nombre del plato.
- **Amigos** — Lista "básica" con sólo texto y un divisor entre filas.

Además incluye un **selector de país** (`MySpinner`) construido sobre un `OutlinedTextField` + `DropdownMenu`.

La app no tiene backend ni persistencia: todos los datos provienen de funciones estáticas en `data/FakeData.kt`. El foco está en la UI declarativa, el manejo de estado con `remember` / `mutableStateOf`, y la composición de componentes reutilizables.

### Para qué sirve

- Aprender los fundamentos de **Jetpack Compose** (Composables, `Modifier`, `Column`, `Box`, `LazyColumn`, `Scaffold`).
- Practicar el patrón de **componentes reutilizables** (`MySpinner`, `ItemListBasic`, `ItemListAdvance`).
- Ver un ejemplo del uso de **Material 3**: `SegmentedButton`, `ListItem`, `DropdownMenu`, `OutlinedTextField`.
- Integrar **Glide** para cargar imágenes remotas en Compose.
- Manejo simple de eventos UI → lógica (callbacks tipo `onSelectItem: (Food) -> Unit`).

---

## Stack técnico

| Tecnología | Versión / Detalle |
|---|---|
| Lenguaje | Kotlin |
| UI | Jetpack Compose + Material 3 |
| Compile SDK | 36 (minorApi 1) |
| Target SDK | 36 |
| Min SDK | 24 |
| Java | 11 |
| Build system | Gradle (Kotlin DSL) con Version Catalog (`libs.versions.toml`) |
| Imágenes | Glide para Compose (`com.github.bumptech.glide:compose`) |
| Íconos | `androidx.compose.material:material-icons-extended` |

Permisos declarados:
- `android.permission.INTERNET` (necesario para que Glide descargue las imágenes de comidas).

---

## Arquitectura

El proyecto sigue una organización simple por capas/funcionalidad, adecuada al alcance educativo. **No** implementa MVVM, Repository ni inyección de dependencias — todo el estado vive en los Composables.

```
app/src/main/java/com/example/jc_listapp/
├── MainActivity.kt              # Punto de entrada. Configura Scaffold + Theme.
├── MainScreen.kt                # Composable MainView: orquesta toda la pantalla.
│
├── data/
│   ├── Food.kt                  # data class Food(name, description, imgUrl, createdBy)
│   └── FakeData.kt              # getCountries(), getFriends(), getAllFoods()
│
└── ui/
    ├── components/
    │   ├── Menu.kt              # MySpinner — selector desplegable reutilizable.
    │   └── itemList.kt          # ItemListBasic + ItemListAdvance.
    │
    └── theme/
        ├── Color.kt             # Paleta de colores.
        ├── Theme.kt             # JC_ListAppTheme — wrapper de MaterialTheme.
        └── Type.kt              # Tipografía Material 3.
```

### Flujo de datos

```
MainActivity
   └─ Scaffold (innerPadding)
        └─ MainView(modifier, onSelectItem)
             ├─ getCountries() / getFriends() / getAllFoods()   ← fuente de datos
             ├─ var selectedIndex by remember { ... }            ← estado local
             │
             ├─ MySpinner(...)                  ← selector de país
             ├─ SingleChoiceSegmentedButtonRow  ← toggle Comidas / Amigos
             │
             ├─ if (selectedIndex == 0) LazyColumn de ItemListAdvance
             └─ if (selectedIndex == 1) Column scrolleable de ItemListBasic
```

El callback `onSelectItem` se define en `MainActivity` y dispara un `Toast` cuando el usuario toca una comida. Es el único puente entre la UI y el sistema Android fuera de la `Activity`.

### Componentes reutilizables

- **`MySpinner(modifier, label, items)`** — Selector estilo dropdown. Internamente combina un `OutlinedTextField` deshabilitado (sólo lectura) con un `DropdownMenu` que se abre al hacer click.
- **`ItemListBasic(text, modifier)`** — Fila simple con texto + `HorizontalDivider`.
- **`ItemListAdvance(...)`** — Fila tipo `ListItem` con imagen remota (Glide), texto principal/secundario, overline ("by ..."), e ícono trailing opcional.

### Recursos

Las medidas comunes (paddings) viven como `dimen` para mantener consistencia visual:

- `common_padding_default` = 16dp
- `common_padding_min`, `common_padding_extra_default` — definidos en `res/values/dimen.xml` y `dimens.xml`.

Los textos visibles están en `res/values/strings.xml` (`text_foods`, `text_friends`, `hint_country`, etc.) para facilitar futura internacionalización.

---

## Cómo correrlo

### Requisitos

- Android Studio (versión reciente, con soporte para Compose y Compile SDK 36).
- JDK 11+.
- Un dispositivo o emulador con **API 24 (Android 7.0) o superior**.
- Conexión a internet (para cargar imágenes de comidas vía Glide).

### Pasos

1. Clonar el repo:
   ```bash
   git clone <url-del-repo>
   cd JC_ListApp
   ```
2. Abrir el proyecto en Android Studio. Esperar a que termine la sincronización de Gradle.
3. Seleccionar un emulador o conectar un dispositivo físico con depuración USB activada.
4. Ejecutar la configuración `app` (▶️).

Desde la línea de comandos:

```bash
./gradlew installDebug      # instala en el dispositivo conectado
./gradlew assembleDebug     # genera APK debug en app/build/outputs/apk/debug/
```

---

## Estructura de uso

1. La app abre directamente en `MainView`.
2. Arriba: selector de país (sólo demostrativo, no filtra nada).
3. Toggle central entre **Comidas** y **Amigos**.
4. La lista correspondiente se renderiza debajo.
5. Tocar una comida → `Toast` con el nombre.

---

## Limitaciones conocidas

Por ser un proyecto educativo:

- No hay persistencia, networking real ni estado global.
- La selección del `MySpinner` no afecta a las listas mostradas.
- No hay tests significativos más allá de los stubs autogenerados (`ExampleUnitTest`, `ExampleInstrumentedTest`).
- El `MySpinner` mantiene `isExpanded = true` al seleccionar un ítem (no se cierra automáticamente) — bug intencional para revisión.

---

## Licencia

Distribuido bajo una licencia **de uso exclusivamente educativo y NO comercial**. Ver el archivo [LICENSE](./LICENSE) para los términos completos.
