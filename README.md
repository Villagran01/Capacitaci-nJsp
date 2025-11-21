📘 Sistema de Gestión de Capacitaciones – Spring Boot + JSP

Este proyecto implementa un sistema interno para la gestión de cursos de capacitación, permitiendo:

Administración de cursos

Gestión de instructores

Inscripción de empleados

Autenticación y autorización por roles

Exposición de servicios REST

Panel administrativo (ADMIN)

Panel de empleado (EMPLEADO)

Uso de un tablero Trello para la planificación del proyecto

🚀 Tecnologías utilizadas

Java 17

Spring Boot 3

Spring MVC con JSP

Spring Security

Spring Data JPA

H2 Database

JSTL

Tomcat embebido

Trello (gestión del proyecto)

📁 Estructura del proyecto
src/
├── main/
│   ├── java/com/empresa/capacitacion/
│   │   ├── CapacitacionJspApplication.java
│   │   ├── config/SecurityConfig.java
│   │   ├── controller/
│   │   │   ├── HomeController.java
│   │   │   ├── AdminCursoController.java
│   │   │   └── EmpleadoCursoController.java
│   │   ├── api/CursoRestController.java
│   │   ├── model/
│   │   │   ├── Curso.java
│   │   │   ├── Instructor.java
│   │   │   ├── Empleado.java
│   │   │   └── Inscripcion.java
│   │   └── repository/
│   │       ├── CursoRepository.java
│   │       ├── InstructorRepository.java
│   │       ├── EmpleadoRepository.java
│   │       └── InscripcionRepository.java
│   │
│   ├── resources/
│   │   ├── application.properties
│   │   └── static/ (CSS, JS, imágenes)
│   │
│   └── webapp/WEB-INF/views/
│       ├── login.jsp
│       ├── home.jsp
│       ├── admin-cursos.jsp
│       ├── admin-curso-form.jsp
│       └── empleado-cursos.jsp
│
└── test/
└── CapacitacionJspApplicationTests.java

⚙️ Instalación y ejecución
1. Clonar el repositorio
   git clone https://github.com/tu-repo/capacitacion-jsp.git

2. Importar en IntelliJ o Spring Tool Suite
3. Ejecutar la clase principal
   CapacitacionJspApplication

4. Abrir en el navegador
   http://localhost:8080/login

5. Usuarios de prueba
   Usuario	Rol	Contraseña
   admin	ADMIN	admin123
   empleado	EMPLEADO	empleado123
   🔐 Seguridad

Spring Security protege todas las rutas:

Ruta	Acceso permitido
/admin/**	Solo ADMIN
/empleado/**	ADMIN o EMPLEADO
/api/**	Usuario autenticado
/h2-console/**	Acceso libre (ambiente desarrollo)

Login: /login
Logout: /logout

🗄️ Base de datos H2

Consola:

http://localhost:8080/h2-console


JDBC URL:

jdbc:h2:mem:capacitaciondb

🌐 Endpoints REST
GET /api/cursos

Devuelve todos los cursos.

POST /api/inscripciones

Registra una inscripción.

Ejemplo:

{
"cursoId": 1,
"empleadoId": 2
}

📌 Gestión del ciclo de vida del proyecto (Trello)

Se creó un tablero Trello con las siguientes columnas:

Backlog

To Do

In Progress

Done

Bloqueado (opcional)

Tareas registradas
🔵 Planificación

Definir requerimientos

Crear diagrama de clases

Diseñar base de datos

Planificar arquitectura del sistema

Definir endpoints REST

Definir roles del sistema

🟢 Desarrollo Backend

Crear proyecto Spring Boot

Implementar entidades JPA

Crear repositorios

Implementar controladores MVC

Crear API REST

Configurar seguridad

🟣 Desarrollo Frontend (JSP)

Crear vistas JSP

Integrar JSTL

Crear formularios CRUD

🟠 Pruebas

Pruebas de seguridad

Pruebas CRUD

Pruebas de inscripción

Pruebas de API

🟡 Despliegue

Generar JAR/WAR

Subir a GitHub

Documentación final

Capturas requeridas

Debes entregar:

Tablero con columnas creadas

Tablero con tareas cargadas

Tablero con tareas en progreso

Tablero con tareas completadas

📦 Compilar el proyecto
mvn clean package


Ejecutar:

java -jar target/capacitacion-jsp-0.0.1-SNAPSHOT.jar

📝 Licencia

Uso académico / interno.

📞 Contacto

Si necesitas asistencia técnica, optimización del código o configuración adicional, puedes solicitar soporte en cualquier momento.