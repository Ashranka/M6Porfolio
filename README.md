# 📚 Sistema de Gestión de Capacitaciones - M6 Portfolio

## 📋 Descripción del Proyecto

Sistema web desarrollado con **Spring Boot** para la gestión integral de capacitaciones de personal en una empresa. La aplicación permite administrar cursos, instructores, empleados e inscripciones, con un sistema robusto de autenticación y autorización basado en roles.

### Características Principales

- ✅ **Gestión de Cursos**: Crear, listar y administrar cursos de capacitación
- ✅ **Gestión de Empleados**: Registro y administración de empleados
- ✅ **Sistema de Inscripciones**: Los empleados pueden inscribirse a cursos disponibles
- ✅ **Panel de Administración**: Vista completa de cursos y empleados inscritos
- ✅ **Autenticación y Autorización**: Sistema de login con roles (ADMIN y EMPLEADO)
- ✅ **API REST**: Endpoints para integración con sistemas externos
- ✅ **Base de Datos H2**: Base de datos en memoria para desarrollo y pruebas

---

## 🛠️ Tecnologías Utilizadas

- **Spring Boot 3.3.5**: Framework principal
- **Spring Data JPA**: Capa de persistencia
- **Spring Security**: Autenticación y autorización
- **Thymeleaf**: Motor de plantillas para vistas
- **H2 Database**: Base de datos en memoria
- **Lombok**: Reducción de código boilerplate
- **Maven**: Gestor de dependencias
- **Java 21**: Lenguaje de programación

---

## 📁 Estructura del Proyecto

```
M6Porfolio/
├── src/
│   ├── main/
│   │   ├── java/com/m6porfolio/
│   │   │   ├── config/          # Configuraciones (DataLoader, etc.)
│   │   │   ├── controller/      # Controladores MVC y REST
│   │   │   │   ├── api/         # REST Controllers
│   │   │   │   └── web/         # MVC Controllers
│   │   │   ├── dto/             # Data Transfer Objects
│   │   │   ├── model/           # Entidades JPA
│   │   │   ├── repository/      # Repositorios Spring Data
│   │   │   ├── security/        # Configuración de seguridad
│   │   │   └── service/         # Lógica de negocio
│   │   └── resources/
│   │       ├── static/          # Archivos e Imágenes
│   │       ├── templates/       # Vistas Thymeleaf
│   │       │   ├── admin/       # Vistas de administrador
│   │       │   └── empleado/    # Vistas de empleado
│   │       └── application.properties
│   └── test/                    # Tests unitarios
├── pom.xml                      # Dependencias Maven
└── README.md                    # Este archivo
```

---

## 🚀 Instrucciones para Ejecutar el Proyecto

### Prerrequisitos

- **Java 21** o superior instalado
- **Maven** (incluido en el proyecto con Maven Wrapper)
- **Git** (opcional, para clonar el repositorio)

### Paso 1: Clonar o Descargar el Proyecto

```bash
# Si usas Git
git clone <url-del-repositorio>
cd M6Porfolio

# O simplemente navega a la carpeta del proyecto
cd c:\Users\andre\Desktop\M6_Evaluacion\M6Porfolio
```

### Paso 2: Compilar el Proyecto

```bash
# En Windows
.\mvnw clean package
```

### Paso 3: Ejecutar la Aplicación

```bash
# En Windows
.\mvnw spring-boot:run
```

La aplicación se iniciará en: **http://localhost:8080**

---

## 👥 Usuarios de Prueba

El sistema viene con usuarios precargados para facilitar las pruebas:

| Usuario    | Contraseña    | Rol      | Descripción                          |
|------------|---------------|----------|--------------------------------------|
| `admin`    | `admin123`    | ADMIN    | Acceso completo al panel de admin    |
| `empleado` | `empleado123` | EMPLEADO | Puede ver e inscribirse en cursos    |

---

## 🌐 Rutas y Funcionalidades

### Rutas Web (MVC)

| Ruta                  | Método | Rol       | Descripción                              |
|-----------------------|--------|-----------|------------------------------------------|
| `/`                   | GET    | Público   | Página de inicio                         |
| `/login`              | GET    | Público   | Formulario de login                      |
| `/admin/cursos`       | GET    | ADMIN     | Panel de gestión de cursos               |
| `/admin/cursos`       | POST   | ADMIN     | Crear nuevo curso                        |
| `/empleado/cursos`    | GET    | EMPLEADO  | Ver cursos disponibles                   |
| `/empleado/inscribir` | POST   | EMPLEADO  | Inscribirse a un curso                   |

### API REST

| Endpoint              | Método | Autenticación | Descripción                    |
|-----------------------|--------|---------------|--------------------------------|
| `/api/cursos`         | GET    | Requerida     | Listar todos los cursos        |
| `/api/inscripciones`  | POST   | Requerida     | Inscribir empleado a un curso  |

---

## 🗄️ Base de Datos H2

La aplicación utiliza H2, una base de datos en memoria. Puedes acceder a la consola web:

- **URL**: http://localhost:8080/h2-console
- **JDBC URL**: `jdbc:h2:mem:testdb`
- **Usuario**: `sa`
- **Contraseña**: `password`

### Datos Precargados

Al iniciar la aplicación, se cargan automáticamente:

- ✅ 2 usuarios (admin y empleado)
- ✅ 1 empleado vinculado al usuario empleado
- ✅ 2 instructores
- ✅ 3 cursos de capacitación

---

## 📊 Modelo de Datos

### Entidades Principales

- **Usuario**: Credenciales y rol del usuario
- **Empleado**: Información del empleado (vinculado a Usuario)
- **Instructor**: Información del instructor
- **Curso**: Información del curso (vinculado a Instructor)
- **Inscripcion**: Relación entre Empleado y Curso

### Relaciones

```
Usuario (1) ←→ (1) Empleado
Instructor (1) ←→ (*) Curso
Curso (*) ←→ (*) Empleado (a través de Inscripcion)
```

---

## 🔒 Seguridad

- **Spring Security** configurado con autenticación basada en formularios
- **BCrypt** para encriptación de contraseñas
- **Roles**: ADMIN y EMPLEADO
- **Protección de rutas** según roles
- **CSRF** habilitado para formularios web
- **Basic Auth** disponible para API REST

---

## 🧪 Cómo Probar la Aplicación

### Escenario 1: Como Administrador

1. Accede a http://localhost:8080
2. Login con `admin` / `admin123`
3. Haz clic en "Gestionar Cursos (Admin)"
4. Crea un nuevo curso completando el formulario
5. Expande "Empleados Inscritos" para ver quiénes están inscritos

### Escenario 2: Como Empleado

1. Accede a http://localhost:8080
2. Login con `empleado` / `empleado123`
3. Haz clic en "Ver Cursos (Empleado)"
4. Haz clic en "Inscribirse" en cualquier curso
5. Verás un mensaje de confirmación

### Escenario 3: Verificar Inscripciones

1. Después de inscribirte como empleado
2. Cierra sesión y login como `admin`
3. Ve a "Gestionar Cursos (Admin)"
4. Expande la sección de empleados inscritos en el curso
5. Verás al empleado Juan Pérez con su email y fecha de inscripción

---

## 📦 Compilar para Producción

```bash
# Compilar JAR ejecutable
.\mvnw clean package

# El JAR se generará en:
# target/M6Porfolio-0.0.1-SNAPSHOT.jar

# Ejecutar el JAR
java -jar target/M6Porfolio-0.0.1-SNAPSHOT.jar
```

---

## 🛠️ Gestión del Proyecto

El proyecto incluye un archivo `PROJECT_MANAGEMENT.md` con un tablero Kanban que documenta:

- Backlog de funcionalidades
- Tareas en progreso
- Tareas completadas
- Planificación de sprints

### Tablero Jira

El proyecto fue gestionado utilizando Jira para el seguimiento de tareas y sprints:

![Tablero Jira](src/main/resources/static/Jira.png)

---

## 📸 Diagramas del Proyecto

### Diagrama de Arquitectura

El siguiente diagrama muestra la arquitectura general del sistema:

![Diagrama 1](src/main/resources/static/diagrama%201.png)

### Diagrama de Base de Datos

Modelo entidad-relación de la base de datos:

![Diagrama 2](src/main/resources/static/diagrama%202.png)

---

## 📝 Notas Adicionales

- La base de datos H2 es **en memoria**, los datos se pierden al reiniciar la aplicación
- Para usar PostgreSQL o MySQL, modifica `application.properties` y agrega las dependencias correspondientes
- El proyecto está configurado para desarrollo, no para producción
- Se recomienda agregar validaciones adicionales y manejo de errores para producción

---