# Prueba Técnica Jikkosoft

Este repositorio contiene los proyectos desarrollados para la prueba técnica de Jikkosoft.  
Incluye:

- **biblioteca-frontend**: Aplicación en Angular para consumir la API.  
- **gestion-biblioteca**: API de gestión de biblioteca en Spring Boot.  
- **SegundoPunto**: Función En lenguaje Java que toma de una lista de enteros y un entero de destino, y toma de la lista los numeros que sumados dan el entero de destino.
- **PrimerPunto**: Carpeta donde esta el diagrma de una base de datos para una plataforma de Blogs sencilla y un documento con la explicación del mismo.

- ---

## Especificaciones del sistema

### Backend (Spring Boot)
- **Lenguaje:** Java 17
- **Framework:** Spring Boot
- **Dependencias principales:**
  - Spring Web
  - Spring Data JPA
  - H2 Database (o tu base de datos preferida)
- **Estructura del proyecto:**
  - `entity/` → clases de entidad
  - `repository/` → interfaces para acceso a datos
  - `service/` → lógica de negocio
  - `controller/` → exposición de endpoints REST
  - `advice` → Manejo centralizado de errores y excepciones con @RestControllerAdvice
  - `config` → → Configuraciones generales (CORS, beans, seguridad, etc.)
  - `DTO` → Clases para transferir datos entre backend y frontend sin exponer las entidades completas.
  - `exception` → Excepciones personalizadas (ResourceNotFoundException, BadRequestException, etc.).
-**Dependencias Principales:**
-Spring Boot Starter Web
-Spring Boot Starter Data JPA
H2 Database (o MySQL/PostgreSQL según configuración)
Spring Boot Starter Validation
Lombok (opcional, para simplificar código)

- **Requisitos para correr:**
  - Java 17 instalado
  - Maven
  - 
- **Comando para ejecutar:**
  Cómo ejecutar el backend:

# Ubicarse en la carpeta del backend
cd biblioteca-backend

# Construir el proyecto
mvn clean install

# Ejecutar la aplicación
mvn spring-boot:run

El backend estará disponible por defecto en http://localhost:8080.

Frontend (biblioteca-frontend)

**Descripción:**
Frontend desarrollado con Angular 17 usando standalone components y comunicación con el backend mediante HttpClient.

biblioteca-frontend/
├─ src/app/
│  ├─ pages/                # Vistas principales
│  │  ├─ home/              # Página principal con botones a módulos
│  │  ├─ book-list/         # Listado de libros
│  │  ├─ book-form/         # Crear/editar libros
│  │  ├─ book-detail/       # Detalle de libro
│  │  ├─ members/
│  │  │  ├─ member-list/    # Listado de miembros
│  │  │  └─ member-form/    # Crear/editar miembros
│  │  └─ loans/
│  │     ├─ loan-list/      # Listado de préstamos
│  │     └─ loan-form/      # Crear/editar préstamos
│  ├─ services/             # Servicios para consumir API (BookService, MemberService, LoanService)
│  ├─ models/               # Interfaces y modelos de datos (Book, Member, Loan)
│  └─ app.routes.ts         # Configuración de rutas del frontend
├─ package.json
└─ angular.json

**Dependencias principales:**

Angular Router

FormsModule

HttpClientModule

**Cómo levantar el frontend:**

cd biblioteca-frontend
npm install
ng serve

El frontend estará disponible en http://localhost:4200.

**Tecnologías utilizadas**
Capa	Tecnología / Herramienta
Backend	Java, Spring Boot, Maven
Base de datos	 / MySQL/PostgreSQL
Frontend	Angular 17, TypeScript, CSS
Herramientas	Git, GitHub, Visual Studio Code

**Requisitos para correr el proyecto**

**Backend**

JDK 17+

Maven

Base de datos  MySQL/PostgreSQL

**Frontend**

Node.js 18+

Angular CLI

npm

**Funcionalidades principales**

Libros: Listar, crear, editar, ver detalles.

Miembros: Listar, crear, editar.

Préstamos: Listar, crear, editar.

Sucursales: Listar y crear nuevas sucursales.

Página principal: Botones de navegación a cada módulo.

**Cómo usar**

##Clonar el repositorio:##

git clone https://github.com/camiloicabra-coder/PruebaTecnicaJikkosoft.git


##Levantar backend:##

cd PruebaTecnicaJikkosoft/biblioteca-backend
mvn clean install
mvn spring-boot:run


##Levantar frontend:##

cd PruebaTecnicaJikkosoft/biblioteca-frontend
npm install
ng serve

Abrir en navegador: http://localhost:4200

**Pruebas de Funcionamiento**
En esta sección se incluirán **capturas de pantalla** que demuestran el correcto funcionamiento tanto del **backend** como del **frontend**.

Las pruebas mostrarán, entre otras cosas:
Endpoints funcionando correctamente en **Postman**  
- CRUD completo (crear, listar, actualizar, eliminar)  
- Navegación entre módulos en el frontend  
- Formularios y validaciones funcionando  
- Respuestas exitosas desde la API
