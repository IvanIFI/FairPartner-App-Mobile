# FairPartner – Mobile

Aplicación Android desarrollada con **Kotlin y Jetpack Compose** para FairPartner, orientada a la gestión de gastos compartidos mediante una experiencia moderna, simple y escalable.

Este repositorio representa una **extracción del cliente móvil Android** de un proyecto mayor desarrollado en un entorno privado (monorepo). Su finalidad es mostrar el diseño de arquitectura móvil, estructura del proyecto y evolución de la aplicación aplicando buenas prácticas de desarrollo Android moderno.

El código se mantiene sincronizado desde el repositorio principal mediante una estrategia de versionado independiente, permitiendo exponer públicamente el cliente móvil sin comprometer el entorno de desarrollo privado.

---

## 🧩 Tech Stack

- Kotlin
- Jetpack Compose
- Material 3
- MVVM
- Clean Architecture inspired
- Hilt
- Retrofit
- OkHttp
- Gson
- Navigation Compose
- Coroutines
- StateFlow
- Timber

---

## 🚀 Ejecución

### Requisitos previos

- Android Studio
- JDK 17
- Android SDK

### Pasos

1. Clonar el repositorio.
2. Abrir el proyecto en Android Studio.
3. Sincronizar Gradle.
4. Ejecutar la aplicación en un emulador o dispositivo físico.

---

## 🌐 Configuración de API

La aplicación consume la API REST de FairPartner.

La URL base se configura en:

```kotlin
ApiConstants.kt
```

### Producción

```kotlin
const val BASE_URL = "https://fairpartner-app.onrender.com/api/"
```

### Desarrollo local

```kotlin
const val BASE_URL = "http://10.0.2.2:8080/api/"
```

> `10.0.2.2` permite acceder al localhost del PC desde el emulador Android.

Si se utiliza dispositivo físico, deberá utilizarse la IP local del equipo donde se ejecuta la API.

---

## 🎯 Objetivo del repositorio

El propósito de este proyecto es reflejar:

- Desarrollo Android moderno con Jetpack Compose.
- Arquitectura escalable y mantenible.
- Aplicación de principios Clean Code y SOLID.
- Separación clara entre UI, dominio y datos.
- Diseño orientado a reutilización de componentes.
- Flujo de trabajo profesional y organización modular.

---

## 🏗 Arquitectura

La aplicación sigue una arquitectura basada en **MVVM + separación por capas**, inspirada en principios de Clean Architecture, priorizando claridad estructural y desacoplamiento.

### Capas principales

- **UI** → Pantallas Compose y componentes reutilizables.
- **ViewModel** → Gestión de estado y lógica de presentación.
- **Domain** → Modelos y reglas de negocio.
- **Data** → Comunicación con API y repositorios.
- **Core** → Configuración, constantes y utilidades comunes.

### Características aplicadas

- Estado desacoplado de la UI.
- Componentes Compose reutilizables.
- Navegación centralizada.
- Separación estricta entre presentación y lógica.
- Inyección de dependencias mediante Hilt.
- Consumo de API desacoplado mediante Retrofit.

---

## 🎨 UI y experiencia de usuario

La interfaz ha sido diseñada utilizando **Jetpack Compose** y Material 3.

El proyecto prioriza:

- Interfaces limpias y modernas.
- Componentes reutilizables.
- Consistencia visual.
- Navegación sencilla.
- Escalabilidad de pantallas y componentes.
- Sistema de diseño centralizado mediante Material 3 Theme.

Incluye:

- Pantallas de autenticación.
- Gestión de grupos.
- Gestión de gastos.
- Liquidaciones.
- Estados vacíos personalizados.
- Componentes reutilizables para cards, dialogs, top bars y formularios.

---

## 🔐 Seguridad

La autenticación se basa en JWT consumiendo la API del backend.

### Implementación

- Gestión persistente del token.
- Interceptor automático con OkHttp.
- Exclusión de endpoints públicos.
- Arquitectura preparada para futuras mejoras de seguridad.

La aplicación delega toda la lógica crítica de autenticación y autorización al backend.

---

## 📡 Networking

La comunicación con la API se realiza mediante:

- Retrofit
- OkHttp
- Gson

Características:

- Interceptor de autenticación JWT.
- Logging de peticiones en desarrollo.
- DTOs desacoplados.
- Manejo centralizado de errores.
- Conversión automática JSON ↔ objetos Kotlin.

---

## 📂 Estructura del proyecto

El proyecto se organiza por responsabilidad funcional y arquitectura:

```text
ui/
 ├── common/
 ├── components/
 ├── features/
 ├── navigation/
 └── theme/

domain/
data/
core/
```

Esto permite mantener el crecimiento del proyecto sin degradar la mantenibilidad.

---

## 🔄 Flujo de trabajo

El proyecto sigue una estrategia de ramas clara:

- `develop` → Desarrollo activo.
- `main` → Versión estable.

Los commits siguen convención estructurada:

- feat
- fix
- refactor
- chore
- docs
- style

---

## 📌 Estado del proyecto

La aplicación se encuentra en desarrollo activo y evoluciona junto al backend principal de FairPartner.

Actualmente incluye:

- Autenticación.
- Gestión de grupos.
- Gestión de gastos.
- Liquidaciones.
- Navegación principal.
- Arquitectura base estable.
- Sistema de diseño y theming unificado.
- Rediseño progresivo de UI y componentes reutilizables.

---

## 📄 Licencia

Este proyecto se distribuye bajo licencia MIT.
