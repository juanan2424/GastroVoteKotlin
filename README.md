# GastroVote

Aplicación Android desarrollada con **Kotlin y Jetpack Compose** para descubrir bares de una ruta de la tapa y publicar reseñas sobre sus tapas.

## Descripción

GastroVote permite consultar información de distintos bares, valorar sus tapas y guardar una reseña por cada bar durante el uso de la aplicación.

La interfaz está diseñada con Material 3 y dispone de tema claro y oscuro.

## Funcionalidades

- Consulta de una ruta con 8 bares.
- Información sobre bares y tapas, incluyendo descripción y precio.
- Valoración de tapas mediante estrellas.
- Selección del tamaño de la tapa.
- Valoración de la relación calidad-precio.
- Indicadores para tapas vegetarianas, sin gluten o picantes.
- Opción para indicar si la tapa ha gustado.
- Aplicación de descuento para estudiantes.
- Campo para escribir comentarios.
- Cálculo y visualización del precio final.
- Publicación y consulta de reseñas por bar.
- Edición de una reseña existente al volver a publicarla.
- Limpieza del formulario con confirmación.
- Sistema de favoritos.
- Interfaz adaptada a los modos claro y oscuro.
- Idiomasa español e inglés.

## Tecnologías utilizadas

- **Kotlin** como lenguaje de programación.
- **Jetpack Compose** para construir la interfaz.
- **Material 3** para los componentes y estilos visuales.
- **Android Studio** como entorno de desarrollo.
- **Recursos XML** para textos y datos iniciales.
- **`remember` y estados** de Compose para gestionar la información de la interfaz.

## Estructura del proyecto

```text
GastroVote/
├── app/
│   └── src/
│       └── main/
│           ├── java/
│           │   └── es.dam.gastrovote.espin/
│           │       ├── MainActivity.kt
│           │       ├── ...
│           │       └── ui/theme/
│           │           ├── Theme.kt
│           │           └── ...
│           └── res/
│               ├── drawable/
│               ├── mipmap/
│               ├── values/
│               │    └── strings.xml
│               └── values-en/
│                   └── strings.xml
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
````

## Organización del código

- `MainActivity.kt`: actividad principal y contenido de la aplicación.
- `Theme.kt`: configuración del tema claro y oscuro.
- `Estilos.kt`: estilos reutilizables de los componentes.
- `strings.xml`: textos y recursos de la aplicación.
- Clases de datos: representan los bares y las reseñas.

## Pruebas de diseño
### 1. Dispositivos y tamaños de pantalla

| Dispositivo   | Orientación | Comprobación | Resultado                                                                                                                     |
|---------------|-------------|---|-------------------------------------------------------------------------------------------------------------------------------|
| Small Phone   | Vertical    | Comprobar que la interfaz se adapta al tamaño de pantalla. | La adaptación es correcta, quizá no ideal pero es funcional                                                                   |
| Medium Tablet | Horizontal  | Comprobar que los componentes se distribuyen correctamente. | Funcionalidad correcta diseño mejorable, pues la foto se queda pequeña y se nota que no está creado para este tipo de pantallas |
| Medium Phone  | Vertical    | Comprobar mediante desplazamiento que se puede acceder a todos los elementos. | Funcionalidad y diseño ideal                                                                                                  |

### 1. Medium Phone

| Captura 1                                                 | Captura 2 |
|-----------------------------------------------------------|---|
| ![Medium Phone 1](capturas/1_MediumPhone_1.png) | ![Medium Phone 2](capturas/1_MediumPhone_2.png) |

### 2. Medium Tablet

| Captura 1 | Captura 2 |
|---|---|
| ![Medium Tablet 1](capturas/1_MediumTablet_1.png) | ![Medium Tablet 2](capturas/1_MediumTablet_2.png) |

### 3. Small Phone

| Captura 1 | Captura 2 |
|---|---|
| ![Small Phone 1](capturas/1_SmallPhone_1.png) | ![Small Phone 2](capturas/1_SmallPhone_2.png) |

### 2. Tema claro y tema oscuro

| Tema | Comprobación | Resultado |
|---|---|---|
| Claro | Comprobar colores, textos y componentes. | ☐ |
| Oscuro | Comprobar colores, textos y componentes. | ☐ |

### 3. Idiomas

| Idioma del dispositivo | Comprobación | Resultado |
|---|---|-----------|
| Español | Comprobar que los textos aparecen en español. | Correcto  |
| Inglés | Comprobar que los textos aparecen en inglés. | Correcto  |

### 4. Tamaño máximo de fuente

| Configuración | Comprobación | Resultado |
|---|---|---|
| Tamaño de fuente del sistema al máximo | Comprobar que los textos siguen siendo legibles y que no se cortan los elementos de la interfaz. | ☐ |

### 5. Casos límite

| Caso | Comprobación | Resultado |
|---|---|---|
| Navegación con ◀ | Recorrer todos los bares y comprobar que desde el primero se pasa al último. | ☐ |
| Navegación con ▶ | Recorrer todos los bares y comprobar que desde el último se pasa al primero. | ☐ |
| Publicar sin estrellas | Comprobar que se puede publicar una reseña sin seleccionar estrellas. | ☐ |
| Precio según tamaño | Comprobar el precio con cada tamaño de tapa. | ☐ |
| Precio con descuento | Comprobar el precio con cada tamaño y con el descuento aplicado. | ☐ |
| Precio sin descuento | Comprobar el precio con cada tamaño sin aplicar el descuento. | ☐ |
| Reseñar dos veces el mismo bar | Comprobar que la segunda reseña sustituye a la anterior y no se duplica. | ☐ |
| Cancelar el diálogo de Limpiar | Comprobar que al cancelar se mantienen los datos del formulario. | ☐ |

## Uso

1. Seleccionar un bar de la ruta.
2. Consultar la información de su tapa.
3. Completar el formulario de valoración.
4. Publicar la reseña.
5. Consultar la reseña guardada o modificarla.
6. Marcar los bares favoritos.

## Autor

Proyecto desarrollado por Juan Antonio Espín Albacete como actividad del módulo Programación multimedia y Dispositivos móviles de 2º de DAM.
