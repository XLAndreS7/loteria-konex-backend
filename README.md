PRUEBA TÉCNICA EQUIPO DESARROLLO – Konex Innovation
Descripción

Aplicación web desarrollada como caso de prueba técnica para la empresa Konex Innovation, cuyo objetivo es gestionar sorteos, billetes y ventas de lotería.
El sistema permite registrar sorteos, crear billetes asociados, venderlos a clientes y consultar el historial de compras.

Tecnologías Utilizadas
Backend
Java 17
Spring Boot 3.5.7
Spring Data JPA
H2 Database (en memoria)
Lombok
JUnit 5 / Mockito (para pruebas)
Frontend
Angular 17
TypeScript
HTML5 / CSS3
Bootstrap / Tailwind (según estilos definidos)
Estructura del Proyecto
loteria-konex/
│
├── backend/
│   ├── src/main/java/com/konex/loteria_konex/
│   │   ├── controller/        → Controladores REST
│   │   ├── entity/            → Entidades JPA (Sorteo, Billete, Cliente)
│   │   ├── repository/        → Repositorios de datos
│   │   ├── service/           → Lógica de negocio
│   │   └── dto/               → Clases para intercambio de datos
│   ├── src/test/java/...      → Pruebas unitarias
│   └── pom.xml                → Configuración Maven
│
└── frontend/
    ├── src/app/
    │   ├── components/        → Componentes Angular (billete, venta, historial)
    │   ├── services/          → Servicio de comunicación con la API
    │   └── app.config.ts
    ├── package.json
    └── angular.json

Instalación y Ejecución
1. Backend
Abre una terminal en la carpeta del proyecto backend:
cd loteria-konex
Compila y ejecuta con Maven:
mvn clean install
mvn spring-boot:run
Accede a la consola de H2 en:
http://localhost:8080/h2-console
URL JDBC: jdbc:h2:mem:testdb
User: sa
Password:
2. Frontend
Abre una nueva terminal en la carpeta del proyecto Angular:
cd frontend
Instala dependencias:
npm install
Inicia la aplicación:
ng serve
Abre el navegador en:
http://localhost:4200
Funcionalidades Principales
1. Gestión de Sorteos
Crear nuevos sorteos con nombre y fecha.
Listar todos los sorteos disponibles.
2. Billetes
Crear billetes asociados a un sorteo.
Ver billetes disponibles por sorteo.
Estado de billete: DISPONIBLE o VENDIDO.
3. Clientes
Registrar nuevos clientes.
Consultar historial de billetes comprados.
4. Ventas
Asociar un billete disponible a un cliente.
Cambiar el estado del billete a vendido.
Pruebas Unitarias
El proyecto incluye configuración para JUnit 5 y Mockito.
Para ejecutar las pruebas:
mvn test
Los resultados se generan en:
target/surefire-reports
Datos de Ejemplo
Al iniciar la aplicación, se cargan datos iniciales en la base H2 (puede personalizarse en data.sql):
Sorteos: varios sorteos de prueba.
Clientes: clientes de ejemplo.
Billetes: creados y disponibles para venta.


Andres Felipe Ospina Falla
Proyecto desarrollado como parte de la Prueba Técnica de Konex Innovation.