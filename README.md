# Gestión de Solicitudes EFT

Aplicación móvil para gestionar solicitudes de atención y soporte. Permite que un cliente registre una solicitud, que un coordinador la revise y asigne, que un técnico registre avances y que el administrador gestione usuarios y catálogos.

**Asignatura:** DSY1105 – Desarrollo de Aplicaciones Móviles, Duoc UC.

**Integrantes:** Daniel Purran y Paula Muñoz González.

**Repositorio:** https://github.com/Sushy-trash/GestionSolicitudes-EFT

## Funcionalidades y roles

| Rol | Funcionalidades principales |
| --- | --- |
| CLIENTE | Registrar y consultar sus solicitudes, consultar historial, adjuntar evidencias, confirmar resolución o solicitar reapertura. |
| COORDINADOR | Consultar solicitudes, revisar, asignar técnico, modificar prioridad y gestionar las transiciones permitidas. |
| TECNICO | Consultar solicitudes asignadas, iniciar trabajo, registrar avances, adjuntar evidencias y resolver. |
| ADMINISTRADOR | Gestionar usuarios y roles, categorías y servicios, consultar solicitudes y resumen. |

Los cuatro roles existen en el código y tienen pantallas asociadas. Se comprobaron el login de cliente, administrador y técnico; falta comprobar el flujo del coordinador. La asignación y el cambio de prioridad están reservados al coordinador. Todos los usuarios cuentan con login, registro (por defecto como cliente), perfil y recuperación simulada de contraseña.

## Arquitectura y tecnologías

- Android: Kotlin, Jetpack Compose, Material 3, MVVM, Navigation Compose, StateFlow y corrutinas.
- Comunicación: Retrofit 2.11.0, OkHttp 4.12.0 y Gson; API REST JSON y multipart para evidencias.
- Backend: Java 21, Spring Boot 4.2.0, Spring Security, Spring Data MongoDB, Maven y Swagger/OpenAPI.
- Persistencia: MongoDB Atlas, DataStore Preferences para sesión y token; Room 2.8.4 tiene entidades y DAO definidos, pero en este commit aún no está conectado a SolicitudRepository.
- Recursos nativos: cámara, Photo Picker/galería y FileProvider.
- Pruebas: JUnit, MockK, kotlinx-coroutines-test y JaCoCo. Hay 66 anotaciones @Test en 10 archivos de pruebas unitarias (incluye un ejemplo) y 4 en pruebas instrumentadas; no equivale a cobertura del 80% ni acredita que se ejecutaron correctamente.

```mermaid
flowchart TD
    UI[Compose / Screens] --> VM[ViewModel / StateFlow]
    VM --> R[Repository]
    R --> HTTP[Retrofit / OkHttp]
    HTTP --> A[Auth 8081]
    HTTP --> S[Solicitudes 8082]
    HTTP --> C[Catálogo 8083]
    S --> A
    S --> C
    A --> M1[(gestion_auth)]
    S --> M2[(gestion_solicitudes)]
    C --> M3[(gestion_catalogo)]
    R --> DS[DataStore de sesión]
    R --> EXT[JSONPlaceholder]
```

## Estructura

- `app/src/main/java/com/example/gestionsolicitudes/`: `ui`, `navigation`, `viewmodel`, `model`, `validation`, `data/remote`, `data/repository`, `data/local`, `security` y `utils`.
- `backend/auth-service/`: autenticación, usuarios, roles y JWT.
- `backend/catalogo-service/`: categorías y servicios, con desactivación lógica.
- `backend/solicitudes-service/`: solicitudes, avances, historial y evidencias.
- `app/src/test/` y `app/src/androidTest/`: pruebas locales e instrumentadas.
- `app/release/GestionSolicitudes-EFT.apk`: ejecutable firmado.

## Requisitos e instalación

Android Studio con SDK 37 para compilar (minSdk 26), JDK 21 para el backend, Git, acceso a MongoDB Atlas y un emulador o dispositivo de prueba. El proyecto usa Gradle Wrapper, AGP 9.4.1 y Kotlin 2.2.10. El acceso a Atlas requiere credenciales válidas y autorización de la IP del equipo.

```powershell
git clone https://github.com/Sushy-trash/GestionSolicitudes-EFT.git
cd GestionSolicitudes-EFT
```

Abrir el directorio raíz en Android Studio y sincronizar Gradle. Si se trabaja con una copia ya existente, guardar cambios propios y actualizar antes de compilar.

### Backend

Abrir tres terminales PowerShell independientes en la raíz. Usar la misma URI completa de MongoDB y el mismo secreto JWT (al menos 32 bytes) en los tres servicios. Solicitar los valores al equipo por un canal privado; no escribirlos en el repositorio. La URI debe incluir la contraseña del usuario de la base de datos.

Terminal 1:

```powershell
cd backend/auth-service
$env:MONGODB_URI = (Read-Host "URI completa de MongoDB").Trim()
$env:JWT_SECRET = (Read-Host "Secreto JWT").Trim()
$env:PASSWORD_RESET_DEMO = "true"
.\mvnw.cmd spring-boot:run
```

Terminal 2:

```powershell
cd backend/catalogo-service
$env:MONGODB_URI = (Read-Host "URI completa de MongoDB").Trim()
$env:JWT_SECRET = (Read-Host "Mismo secreto JWT").Trim()
.\mvnw.cmd spring-boot:run
```

Terminal 3:

```powershell
cd backend/solicitudes-service
$env:MONGODB_URI = (Read-Host "URI completa de MongoDB").Trim()
$env:JWT_SECRET = (Read-Host "Mismo secreto JWT").Trim()
.\mvnw.cmd spring-boot:run
```

Esperar a que los servicios inicien. Mantener las terminales abiertas. Comprobar desde otra terminal:

```powershell
8081,8082,8083 | ForEach-Object {
    Test-NetConnection localhost -Port $_ |
    Select-Object RemotePort,TcpTestSucceeded
}
```

| Servicio | Puerto | BD MongoDB | Swagger |
| --- | --- | --- | --- |
| Auth | 8081 | gestion_auth | http://localhost:8081/swagger-ui/index.html |
| Solicitudes | 8082 | gestion_solicitudes | http://localhost:8082/swagger-ui/index.html |
| Catálogo | 8083 | gestion_catalogo | http://localhost:8083/swagger-ui/index.html |

### Conectar Android al backend (ADB Reverse)

La versión final de `utils/Constants.kt` apunta a `http://127.0.0.1:8081/`, `http://127.0.0.1:8082/` y `http://127.0.0.1:8083/`. Por ello, **se debe configurar ADB Reverse**, tanto para ejecutar el proyecto como para probar el APK firmado.

Con el emulador encendido, obtener la ruta del SDK desde `local.properties` (generado por Android Studio):

```powershell
$sdk = (Get-Content .\local.properties |
    Where-Object { $_ -match '^sdk\.dir=' } |
    Select-Object -First 1) -replace '^sdk\.dir=', ''
$sdk = $sdk.Replace('\:', ':').Replace('\\', '\')
$adb = Join-Path $sdk "platform-tools\adb.exe"
Test-Path $adb
& $adb devices
& $adb reverse tcp:8081 tcp:8081
& $adb reverse tcp:8082 tcp:8082
& $adb reverse tcp:8083 tcp:8083
& $adb reverse --list
```

Si hay varios dispositivos, agregar `-s ID_DEL_DISPOSITIVO` después de `& $adb`. Volver a configurar las redirecciones si se pierden al reiniciar el emulador. En el PC de Daniel, ADB está en `F:\SDKandroidstudio\platform-tools\adb.exe`. En otro equipo la ruta puede ser distinta. Ejecutar Run App desde Android Studio.

La alternativa habitual del emulador oficial es `10.0.2.2` en los tres puertos; requiere cambiar Constants y recompilar. En nuestro equipo produjo un timeout de Retrofit, por lo que se optó por ADB Reverse. El HTTP sin cifrar está habilitado en el entorno académico, no debe usarse así en producción.

## API REST

El login devuelve un JWT válido durante 3600 segundos. Los endpoints protegidos requieren `Authorization: Bearer <token>`. Los DTO de auth usan `correo` y `password`; el backend responde `token`, `tipo` y `usuario`. La API no devuelve el hash de contraseña. Los permisos se verifican en el servidor y se valida acceso a la solicitud según el usuario.

### Auth (8081)

| Método | Ruta | Acceso |
| --- | --- | --- |
| POST | /api/auth/register | Público |
| POST | /api/auth/login | Público |
| POST | /api/auth/recuperar-password | Público, modo demo |
| POST | /api/auth/restablecer-password | Público, modo demo |
| GET | /api/usuarios | Administrador |
| GET | /api/usuarios/{id} | Administrador |
| PUT | /api/usuarios/{id}/rol?rol=ROL | Administrador |
| GET | /api/usuarios/tecnicos | Administrador o coordinador |
| GET | /api/usuarios/tecnicos/{id} | Administrador o coordinador |
| GET, PUT | /api/usuarios/perfil | Usuario autenticado |

### Catálogo (8083)

| Método | Ruta | Acceso |
| --- | --- | --- |
| GET | /api/categorias, /api/servicios | Consulta de activos |
| GET | /api/categorias/{id}, /api/servicios/{id} | Consulta por ID |
| GET | /api/categorias/todas, /api/servicios/todos | Administrador |
| POST | /api/categorias, /api/servicios | Administrador |
| PUT, DELETE | /api/categorias/{id}, /api/servicios/{id} | Administrador |
| PATCH | /api/categorias/{id}/activar, /api/servicios/{id}/activar | Administrador |

El DELETE de catálogos desactiva el registro sin borrarlo físicamente.

### Solicitudes (8082)

| Método | Ruta (prefijo /api/solicitudes) | Acceso |
| --- | --- | --- |
| POST | / | Cliente |
| GET | /, /{id}, /codigo/{codigo} | Roles autorizados según pertenencia |
| PATCH | /{id}/asignar | Coordinador |
| PATCH | /{id}/prioridad | Coordinador |
| PATCH | /{id}/estado | Cliente, coordinador o técnico según transición |
| POST | /{id}/avances | Técnico asignado |
| GET | /{solicitudId}/historial | Roles autorizados |
| POST | /{solicitudId}/evidencias | Cliente o técnico autorizado |
| GET | /{solicitudId}/evidencias | Roles autorizados |
| GET | /{solicitudId}/evidencias/{evidenciaId} | Roles autorizados |
| GET | /{solicitudId}/evidencias/{evidenciaId}/archivo | Roles autorizados |

Para subir evidencia se utiliza multipart/form-data con `archivo` (PNG/JPG de hasta 1 MB) y `descripcion` opcional (máximo 1000 caracteres). El backend guarda archivos en `uploads/evidencias` y metadata en MongoDB; conservar la carpeta del servidor. No se implementa DELETE de solicitudes: se gestionan mediante estados.

### API externa

GET https://jsonplaceholder.typicode.com/posts, consumida por `ExternalRetrofitClient.kt`, `ExternalApiService.kt`, `ExternalRepository.kt` y `ExternalViewModel.kt`. Se muestra en la pantalla de publicaciones externas. Es independiente del backend y no utiliza el JWT de la aplicación.

### Demo de recuperación de contraseña

Con `PASSWORD_RESET_DEMO=true` (solo para cuentas ficticias), ejecutar POST `/api/auth/recuperar-password` con JSON `{"correo":"cliente@prueba.com"}`. Si la cuenta existe y está activa, el servidor muestra un token temporal en su consola privada (15 minutos). Ejecutar POST `/api/auth/restablecer-password` con `{"token":"TOKEN_RECUPERACION","nuevaPassword":"NUEVA_CLAVE_DE_PRUEBA"}`. El token se invalida al usarlo, y la contraseña se guarda mediante BCrypt. Probar login con la nueva contraseña. No requiere JWT previo ni utiliza correo real. No usar esta simulación en producción.

## Pruebas y generación del APK

Compilar cada servicio desde su carpeta: `.\mvnw.cmd clean package -DskipTests`. Para ejecutar pruebas de backend, `.\mvnw.cmd test` (requiere contexto y configuración válida).

Desde la raíz de Android:

```powershell
.\gradlew.bat assembleDebug
.\gradlew.bat testDebugUnitTest
.\gradlew.bat createDebugUnitTestCoverageReport
```

Si una tarea de cobertura difiere en la versión del plugin, listar con `.\gradlew.bat tasks --all | Select-String -Pattern "coverage|jacoco"`. Revisar el informe generado antes de afirmar porcentaje de cobertura. Con emulador, `.\gradlew.bat connectedDebugAndroidTest` ejecuta pruebas instrumentadas; revisar si interactúan con cuentas de prueba.

APK: [app/release/GestionSolicitudes-EFT.apk](app/release/GestionSolicitudes-EFT.apk). Se generó mediante Build → Generate Signed App Bundle or APK → APK → keystore → release. El archivo .jks debe guardarse fuera del repositorio (carpeta privada propuesta F:\Keystores; confirmar la ubicación real). Su clave y contraseñas no se publican. Verificación realizada con apksigner: Verifies, V2=true, RSA 2048 bits, un firmante, código 0.

```powershell
& "F:\SDKandroidstudio\build-tools\36.0.0\apksigner.bat" verify --verbose --print-certs ".\app\release\GestionSolicitudes-EFT.apk"
```

Para instalarlo, usar `& $adb install ".\app\release\GestionSolicitudes-EFT.apk"` con el dispositivo preparado y las redirecciones configuradas. La versión release puede tener conflicto con una instalación debug por diferencia de certificados: usar un emulador de prueba separado o respaldar antes de desinstalar (se perderían los datos locales).

## Colaboración y estado del código

Repositorios y commits: https://github.com/Sushy-trash/GestionSolicitudes-EFT/commits/main/
Durante el desarrollo, Daniel reportó pruebas de backend, recuperación, conectividad y firma del APK. Los commits de Paula incluyen integración de pantallas de usuarios y evidencias, recuperación y pruebas Android. El historial remoto y las tareas de Trello deben mostrarse como evidencia de trabajo; el ZIP no trae el tablero ni el historial Git completo. No publicar contraseñas, tokens, archivos .jks ni registros de depuración.

### Verificaciones antes de entregar

- Login, generación JWT y recuperación en Swagger; login cliente, administrador y técnico en Android: comprobados por Daniel durante el desarrollo.
- APK firmado y verificado: confirmado; confirmar instalación y flujo de la versión release.
- Cuarto rol: comprobar coordinador, asignación, prioridad y flujo completo de estados.
- Room: implementar o demostrar una integración efectiva de los DAO con Repository; DataStore sí guarda sesión.
- Recuperación Android: comprobar la ruta RESET_PASSWORD; el ZIP registra dos composables con la misma ruta y uno tiene callback pendiente.
- Generar y adjuntar resultados de pruebas y cobertura del 80% exigido en la pauta (sin inventar resultados).
- Probar recursos nativos, API externa, formularios, navegación, perfil y permisos. Adjuntar evidencia Trello.
- Entregar en AVA (proyecto grupal y formulario individual). No modificar el repositorio después del plazo de entrega.
