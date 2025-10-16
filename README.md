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

- **Prueba de aplicación en postman**
- ##Registrar biblioteca
<img width="1311" height="650" alt="Captura de pantalla 2025-10-15 211127" src="https://github.com/user-attachments/assets/22d20a29-a92d-4102-b020-b6d10fa469e6" />
##Listar sedes de biblioteca
-<img width="1286" height="640" alt="Captura de pantalla 2025-10-15 212235" src="https://github.com/user-attachments/assets/10493cdc-4584-4d91-8c42-e4200e1804fb" />
##Crear libro
<img width="1312" height="639" alt="Captura de pantalla 2025-10-15 212916" src="https://github.com/user-attachments/assets/6d72c61b-9515-4ef2-ae02-7697b684b4db" />
##Error al crear un libro con el mismo isbn
<img width="1334" height="645" alt="Captura de pantalla 2025-10-15 213111" src="https://github.com/user-attachments/assets/ccfa10bc-2203-4a8b-9a8b-50312e5116be" />
##Listar libros
<img width="1324" height="649" alt="Captura de pantalla 2025-10-15 213247" src="https://github.com/user-attachments/assets/48fcd041-e949-4589-b71a-8eddca4fcb7f" />
##Crear usuario
<img width="1318" height="639" alt="Captura de pantalla 2025-10-15 213511" src="https://github.com/user-attachments/assets/f1c89896-9cc3-4618-bc55-9fd44a025911" />
##Listar usuarios
<img width="1311" height="648" alt="Captura de pantalla 2025-10-15 213624" src="https://github.com/user-attachments/assets/5e287617-f46e-4e4d-8aac-430f88a1a9c4" />
##Prestar libro
<img width="1310" height="644" alt="Captura de pantalla 2025-10-15 213753" src="https://github.com/user-attachments/assets/8c482a98-af64-449d-a6f2-4931cf038d9d" />
##Listar libros prestados
<img width="1325" height="653" alt="Captura de pantalla 2025-10-15 213932" src="https://github.com/user-attachments/assets/7240bce4-d700-47fd-a252-27826230c4e6" />
##Listar prestamo por ID de usuario
<img width="1330" height="654" alt="Captura de pantalla 2025-10-15 214253" src="https://github.com/user-attachments/assets/2625288e-ef88-4c00-9796-36d8632296f1" />

**Prueba de aplicación en Angular**

##Pagina de inicio con 3 botones funcionales 
<img width="988" height="682" alt="Captura de pantalla 2025-10-15 214641" src="https://github.com/user-attachments/assets/22a38c33-8304-46e6-93a9-51c26bf48be9" />
##Lista de libros con boton para agregar libros
<img width="971" height="671" alt="Captura de pantalla 2025-10-15 214819" src="https://github.com/user-attachments/assets/3649a5e6-d15c-43fb-beb6-83986e79778e" />
##Al darle click en el nombre del libro nos direcciona a la siguiente ruta donde podemos ver las especificaciones del libro, podemos hacer un prestamo 
<img width="981" height="671" alt="Captura de pantalla 2025-10-15 215022" src="https://github.com/user-attachments/assets/c7587ea2-61f1-44a5-b24e-aca04a12c06f" />
##ventana para crear un libro
<img width="1000" height="668" alt="Captura de pantalla 2025-10-15 215330" src="https://github.com/user-attachments/assets/7fa5636b-7496-4ab9-81f2-72aa839ec7d5" />
##Ruta donde nos muestra la lista de miembros, se puede crear, editar o eliminar un usuario
<img width="983" height="685" alt="Captura de pantalla 2025-10-15 215428" src="https://github.com/user-attachments/assets/d61a8e81-162c-43f3-b207-e78959f9b293" />
##Editar un miembro, donde puede pasar de Activo a Inactivo
<img width="983" height="554" alt="Captura de pantalla 2025-10-15 215632" src="https://github.com/user-attachments/assets/f99ea51b-649f-4831-8775-59f65f144629" />
##Eliminar un miembro
<img width="983" height="665" alt="Captura de pantalla 2025-10-15 215741" src="https://github.com/user-attachments/assets/1584ec86-df4d-4cb9-a67c-8514da0b2944" />
##Agregar un nuevo miembro
<img width="973" height="644" alt="Captura de pantalla 2025-10-15 215816" src="https://github.com/user-attachments/assets/bd23c6af-86ac-4116-981a-aba3117ed7a4" />
##Ruta que nos muestra la lista de prestamos, donde se puede editar, eliminar, generar un nuevo prestamo y buscar los prestamos que tiene un miembro por su Id, en los nombres de los libros se al dar click se puede ver las especificaciones del libro
<img width="1129" height="675" alt="Captura de pantalla 2025-10-15 215914" src="https://github.com/user-attachments/assets/922d218a-da50-4c01-ab52-fea6943b950e" />
##Editar un prestamo
<img width="975" height="665" alt="Captura de pantalla 2025-10-15 220253" src="https://github.com/user-attachments/assets/94d22d22-fa40-4136-bc79-fd733d68774f" />
##Eliminar un prestamo
<img width="1088" height="676" alt="Captura de pantalla 2025-10-15 220330" src="https://github.com/user-attachments/assets/7e29185c-d88f-4e48-ab67-a7f3a71ae2ba" />
##Ver prestamos por Id de usuario
<img width="1016" height="681" alt="Captura de pantalla 2025-10-15 220435" src="https://github.com/user-attachments/assets/144136a7-fce1-40a9-bea4-e3c5b285f98f" />
##Generar un nuevo prestamo
<img width="977" height="673" alt="Captura de pantalla 2025-10-15 220704" src="https://github.com/user-attachments/assets/4c50b943-e94d-459c-bf47-ba001684c8e5" />
##Al darle un click ensima del nombre de un libro nos muestra sus especificaciones 
<img width="975" height="676" alt="Captura de pantalla 2025-10-15 220748" src="https://github.com/user-attachments/assets/62713922-2a33-4da3-bfe5-d9895523c588" />

**Esquemas de la base de datos del primer punto**
##subo aca dos imagenes de los esquemas de la base de datos del primer punto de la prueba tecnica, porque tuve inconvenientes al subir todos los archivos en un solo repositorio.
![esquema de base de datos](https://github.com/user-attachments/assets/4c46c536-9d21-440c-845b-6471aca45f35)

![esquema base de datos plataforma de blogs sencilla](https://github.com/user-attachments/assets/3d4a4667-4a7a-4ceb-918a-9d58029d5f52)









