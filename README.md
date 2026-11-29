# TechServices - Módulo de Gestión de Órdenes de Servicio (Java + JDBC + MySQL)

**Evidencia:** GA7-220501096-AA2-EV01  
**Aprendiz:** Juan Felipe Castañeda Cortes  
**Programa:** Análisis y Desarrollo de Software (ADSO) - SENA  
**Proyecto Formativo:** Construcción de software integrador de tecnologías orientadas a servicios  

## 1. Descripción del Módulo
Codificación del módulo de gestión de órdenes de servicio en Java aplicando el patrón arquitectónico **DAO (Data Access Object)**, **Singleton** para la conexión **JDBC** hacia **MySQL**, y consultas parametrizadas (`PreparedStatement`) para prevenir inyección SQL.

## 2. Estándares de Codificación Aplicados (Java Naming Conventions)
* **Paquetes (`lowercase`):** `com.techservices.moduloordenes.{config, model, dao, app}`
* **Clases (`PascalCase`):** `ConexionBD`, `OrdenServicio`, `OrdenServicioDAO`, `PrincipalTechServices`
* **Métodos (`camelCase` con verbos):** `obtenerConexion()`, `insertarOrden()`, `listarOrdenes()`, `buscarOrdenPorCodigo()`, `actualizarOrden()`, `eliminarOrden()`
* **Variables y atributos (`camelCase`):** `idOrden`, `codigoOrden`, `clienteNombre`, `valorEstimado`, `listaOrdenes`
* **Constantes (`UPPER_SNAKE_CASE`):** `URL_BD`, `USUARIO_BD`, `DRIVER_JDBC`

## 3. Instrucciones de Ejecución
1. Ejecutar el script `database/techservices_db.sql` en MySQL Workbench o servidor MySQL local.
2. Agregar el conector `mysql-connector-j-8.x.x.jar` al *Classpath* del proyecto en IntelliJ IDEA / NetBeans / VS Code.
3. Ejecutar la clase `com.techservices.moduloordenes.app.PrincipalTechServices`.
