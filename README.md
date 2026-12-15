# CampusGo

## Descripción

CampusGo es una aplicación móvil Android para registrar, consultar y administrar lugares de interés dentro de un campus universitario.

## Funcionalidades

- Crear, consultar, editar y eliminar lugares.
- Buscar y filtrar lugares por categoría.
- Registrar descripciones y coordenadas.
- Seleccionar fotografías de la galería o capturarlas con la cámara.
- Abrir ubicaciones en una aplicación de mapas.
- Guardar registros y fotografías localmente.

## Tecnologías

- Kotlin
- Android SDK
- AndroidX AppCompat
- Material Components
- Gradle con Kotlin DSL
- JUnit

## Arquitectura

- Presentación: MainActivity, PlaceFormActivity, PlaceViewModel, PlaceFormViewModel y PlacePresenter.
- Negocio: PlaceService y PhotoService.
- Repositorios: contratos e implementaciones para acceder a los datos.
- Base de datos: SQLite mediante SQLiteOpenHelper.
- Inyección de dependencias: AppContainer.
- Almacenamiento local: fotografías y migración de registros anteriores.
- Entidades: Place.

## Arquitectura

- Presentación: MainActivity y PlacePresenter.
- Negocio: PlaceService y PhotoService.
- Repositorios: contratos e implementaciones para acceder a los datos.
- Origen de datos: almacenamiento local de lugares y fotografías.
- Entidades: Place.

## Mockups

Los diseños de referencia se encuentran en `docs/mockups/` y utilizan los estilos compartidos de `docs/styles/mockups.css`.

- [Listado de lugares](docs/mockups/listado-lugares.html)
- [Formulario de lugar](docs/mockups/formulario-lugar.html)
- [Confirmación de eliminación](docs/mockups/confirmar-eliminacion.html)
- [Logotipo conceptual](docs/mockups/campusgo-logo.svg)

Los mockups representan propuestas visuales de referencia. La interfaz funcional de Android se implementa con Kotlin y componentes nativos de Material.

## Ejecución

1. Abrir el proyecto en Android Studio.
2. Esperar la sincronización de Gradle.
3. Seleccionar un dispositivo compatible.
4. Ejecutar la aplicación.

Para verificar el proyecto, ejecutar en PowerShell:
.\gradlew.bat testDebugUnitTest
.\gradlew.bat assembleDebug

## Task 6 - CRUD and Database Implementation

### Completed functionalities

- Create, read, update and delete campus places.
- Dedicated activity for creating and editing places.
- Confirmation dialog before updating a place.
- Confirmation dialog before deleting a place.
- Search places and access their edit mode.
- Local SQLite database implementation.
- Persistent storage using the campusgo.db database.
- Migration mechanism from SharedPreferences to SQLite.
- Integration of SQLite with the existing repository.
- English source code and default language resources.
- Preservation of the existing application architecture.

### Database

Database name: `campusgo.db`

Table: `places`

| Column      | Data type | Constraint  |
| ----------- | --------- | ----------- |
| id          | TEXT      | PRIMARY KEY |
| name        | TEXT      | NOT NULL    |
| category    | TEXT      | NOT NULL    |
| description | TEXT      | NOT NULL    |
| latitude    | REAL      | Optional    |
| longitude   | REAL      | Optional    |
| imageUri    | TEXT      | Optional    |

The database supports CRUD operations and preserves records between application executions without requiring external services.

### Testing

- [x] Gradle unit test task.
- [x] Android debug build.
- [x] SQLite database inspection.
- [x] Place creation.
- [x] Place retrieval.
- [x] Place update.
- [x] Data persistence after restarting the application.
- [ ] Place deletion verification.
- [ ] Search and edit verification.
- [ ] Update and delete confirmation verification.
- [ ] Legacy data migration verification.

### Pending activities

- Complete the remaining functional tests.
- Record the application demonstration.
- Add the demonstration video link.
- Submit the pull request for professor review.

### Demo video

Pending recording.

## Estado

Proyecto académico en desarrollo.

## Repositorio

https://github.com/MineProjects-Caguiret/campus.go
