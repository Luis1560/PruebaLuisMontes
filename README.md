# Rick and Morty App

Prueba técnica para Desarrollador Android Jr.

Aplicación nativa en Kotlin que consume la [Rick and Morty API](https://rickandmortyapi.com/). Permite registrarse e iniciar sesión de forma local, explorar personajes con búsqueda y paginación, ver su detalle con la lista de episodios y guardar favoritos que se conservan sin conexión.

## Capturas

| Login | Lista | Detalle | Favoritos |
|---|---|---|---|
| ![Login](screenshots/login.png) | ![Lista](screenshots/list.png) | ![Detalle](screenshots/detail.png) | ![Favoritos](screenshots/favorites.png) |

## Funcionalidades

### Obligatorias

- [x] **Login local con Room:** registro de usuarios con validación de campos (nombre, formato de correo, contraseña de mínimo 6 caracteres y confirmación), detección de correo duplicado y mensajes de error por credenciales incorrectas.
- [x] **Lista de personajes:** nombre, especie, estado y foto; paginación infinita con reintento si falla la carga de una página; búsqueda por nombre; indicadores de carga y de error, con mensaje específico cuando no hay conexión.
- [x] **Detalle:** imagen, género, especie, estado, ubicación, lista de episodios y botón para marcar como favorito.
- [x] **Favoritos con Room:** pantalla de favoritos que se actualiza en tiempo real, persiste al cerrar la app y funciona sin conexión.

### Deseables

- [x] Inyección de dependencias con Hilt
- [x] Clean Architecture (data / domain / ui)
- [x] Pull to refresh y estado vacío
- [ ] Filtros por estado y especie
- [ ] Marcar episodios como vistos
- [ ] Acceso a favoritos con huella

## Arquitectura

MVVM + Clean Architecture, separada en capas:

```
ui/       Pantallas en Compose, ViewModels y UiState (estado de cada pantalla)
domain/   Modelos de negocio e interfaces de los repositorios
data/     Implementación de repositorios, API (Retrofit), base de datos (Room),
          DTOs, entidades, mappers y hash de contraseñas
di/       Módulos de Hilt (red, base de datos y repositorios)
```

La capa `ui` solo conoce las interfaces definidas en `domain`. No sabe si los datos vienen de Retrofit o de Room, por lo que la fuente de datos se puede cambiar sin modificar las pantallas ni los ViewModels.

Cada pantalla sigue un flujo de datos unidireccional: el ViewModel expone un `StateFlow` con el estado y la UI le envía eventos (`onQueryChange`, `toggleFavorite`, `login`, etc.). Las pantallas se dividen en un composable con estado (`Screen`) y uno sin estado (`Content`), que se puede previsualizar.

## Tecnologías

| Librería | Uso |
|---|---|
| Kotlin + Jetpack Compose (Material 3) | UI declarativa |
| Retrofit + Gson | Peticiones HTTP a la API |
| Room | Base de datos local (usuarios y favoritos) |
| Hilt | Inyección de dependencias |
| Coil | Carga de imágenes |
| Navigation Compose | Navegación entre pantallas |
| Coroutines + StateFlow | Asincronía y estado reactivo |

## Decisiones técnicas

- **Contraseñas:** nunca se guardan en texto plano. Se almacena un hash SHA-256 con un salt aleatorio único por usuario (`SecureRandom`). En un entorno de producción se usaría un algoritmo diseñado para contraseñas, como bcrypt, PBKDF2 o Argon2.
- **Mensaje genérico en el login:** ante credenciales incorrectas se muestra "Correo o contraseña incorrectos", sin indicar cuál de los dos falló, para no revelar qué correos están registrados.
- **Correo normalizado:** se guarda y se busca en minúsculas y sin espacios. Además, la columna tiene un índice único en Room como segunda barrera contra duplicados.
- **Búsqueda con debounce:** se esperan 500 ms después de la última tecla antes de consultar la API y se cancela la búsqueda anterior, para no hacer una petición por cada letra.
- **Manejo de errores:** se distingue entre falta de conexión (`IOException`) y otros errores para mostrar mensajes claros. Un 404 de la búsqueda se interpreta como "sin resultados" y no como error. `CancellationException` se relanza para no romper la cancelación de corrutinas.
- **Episodios:** la API devuelve un objeto cuando se pide un solo episodio y una lista cuando se piden varios, así que el repositorio maneja ambos casos (0, 1 o más ids).
- **Navegación:** después del login o el registro se limpia la pila (`popUpTo` con `inclusive`), de modo que el botón atrás no regresa a la pantalla de autenticación.

## Cómo ejecutar

1. Clonar el repositorio:
   ```bash
   git clone <URL_DEL_REPOSITORIO>
   ```
2. Abrir el proyecto en Android Studio <VERSIÓN> o superior.
3. Ejecutar en un emulador o dispositivo con Android <VERSIÓN_MIN_SDK> o superior.
4. Crear una cuenta en la pantalla de registro e iniciar sesión.

## Autor

**Luis Montes**