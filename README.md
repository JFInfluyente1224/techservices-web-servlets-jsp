# TechServices - Módulo Web con Java Servlets (GET/POST), JSP y JDBC

**Evidencia:** GA7-220501096-AA2-EV02  
**Aprendiz:** Juan Felipe Castañeda Cortes  
**Programa:** Análisis y Desarrollo de Software (ADSO) - SENA  
**Proyecto Formativo:** Construcción de software integrador de tecnologías orientadas a servicios  

## 1. Arquitectura y Componentes Implementados
* **Controlador (`OrdenServicioServlet.java`):** Implementa `doGet` (listado general, filtrado por parámetro `?estado=`, carga de edición y eliminación) y `doPost` (procesamiento de formularios HTML de registro y actualización).
* **Vistas HTML y JSP (`index.html`, `ordenes.jsp`, `editar_orden.jsp`):** Formularios HTML (`method="GET"` y `method="POST"`), directivas `<%@ page %>` y `<%@ taglib %>`, etiquetas JSTL (`<c:forEach>`, `<c:if>`, `<c:out>`), expresiones EL (`${...}`) y scriptlets/expresiones JSP (`<%= new Date() %>`).
* **Persistencia JDBC (`ConexionBD.java` y `OrdenServicioDAO.java`):** Conexión parametrizada contra MySQL (`database/techservices_db.sql`).

## 2. Despliegue y Pruebas
1. Importar y ejecutar `database/techservices_db.sql` en MySQL.
2. Abrir el proyecto Maven en NetBeans, IntelliJ IDEA o Eclipse y desplegar en **Apache Tomcat 10+**.
3. Acceder desde el navegador a `http://localhost:8080/TechServicesWeb/`.
