# 🏨 Sistema de Gestión de Reservas (CRUD JavaFX)
[Video presentacion final proyecto intermodular](https://gvaedu-my.sharepoint.com/:v:/g/personal/adrgarber2_alu_edu_gva_es/IQDSaZSR9eYET7iDNN_KO0XKAc6G_NJmckmaDOQW6101ux0?e=mLkfQJ&nav=eyJyZWZlcnJhbEluZm8iOnsicmVmZXJyYWxBcHAiOiJTdHJlYW1XZWJBcHAiLCJyZWZlcnJhbFZpZXciOiJTaGFyZURpYWxvZy1MaW5rIiwicmVmZXJyYWxBcHBQbGF0Zm9ybSI6IldlYiIsInJlZmVycmFsTW9kZSI6InZpZXcifX0%3D)

Este es un proyecto de escritorio desarrollado en **Java** utilizando **JavaFX** para la interfaz gráfica y **MySQL** como motor de base de datos. La aplicación permite gestionar de forma integral un sistema de reservas, usuarios, recursos y sus horarios.

## 🚀 Funcionalidades Principales

La aplicación se divide en 4 módulos clave, cada uno con un CRUD completo (Crear, Leer, Actualizar, Borrar):

1.  **Gestión de Recursos**: Control de salas, proyectores o equipos disponibles.
2.  **Gestión de Usuarios**: Registro y administración de los clientes o empleados.
3.  **Control de Horarios**: Definición de franjas horarias (Lunes a Domingo).
4.  **Sistema de Reservas**: El núcleo de la aplicación, que conecta usuarios con recursos en fechas y horas específicas.

## 🛠️ Tecnologías Utilizadas

* **Lenguaje**: Java 17+
* **Interfaz Gráfica**: JavaFX y Scene Builder.
* **Base de Datos**: MySQL.
* **Patrón de Diseño**: DAO (Data Access Object) para separar la lógica de negocio de la persistencia de datos.
* **Gestor de Dependencias**: Maven / Gradle.

## 📋 Estructura del Proyecto

* `com.adrian.CRUDReservas.model`: Contiene las clases POJO (Usuario, Recurso, Reserva, Horario) con propiedades de JavaFX para el enlace de datos.
* `com.adrian.CRUDReservas.dao`: Clases encargadas de las consultas SQL (Select, Insert, Update, Delete).
* `com.adrian.CRUDReservas.controller`: Lógica de la interfaz, manejo de eventos y control de los componentes FXML.
* `com.adrian.CRUDReservas.main`: Punto de entrada de la aplicación.

## 💡 Cómo funciona la aplicación

### Interacción Avanzada con Tablas
El sistema incluye una lógica de **"Maestro-Detalle"**:
- Al hacer clic en cualquier fila de las tablas (`TableView`), los datos se cargan automáticamente en el formulario de edición.
- El sistema bloquea las claves primarias (IDs) al editar para proteger la integridad de la base de datos.
- El botón **"Actualizar/Añadir"** utiliza la lógica `ON DUPLICATE KEY UPDATE`, permitiendo que un mismo botón sirva para crear registros nuevos o modificar los existentes.

### Búsqueda Dinámica (Multicriterio)
Cada pestaña incluye un buscador que permite filtrar los datos por varios campos a la vez sin necesidad de refrescar la aplicación completa.

### Integridad de Datos
El sistema de Reservas valida las **Foreign Keys**, asegurando que no se pueda crear una reserva para un recurso o usuario que no exista previamente.

## ⚙️ Instalación y Configuración

1.  **Base de Datos**: Importar el script SQL adjunto para crear las tablas `recurso`, `usuario`, `horario` y `reserva`.
2.  **Conexión**: Configurar las credenciales de MySQL en la clase `Conexion.java` (Host, Puerto, Usuario y Contraseña).
3.  **Ejecución**: Ejecutar la clase `Launcher.java` para iniciar la interfaz de JavaFX.

---
Adrián Andrés García Bernabeu
