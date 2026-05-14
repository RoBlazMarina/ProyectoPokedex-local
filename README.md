📘 README — Proyecto Pokedex en BD Local
Autoría: Marina Rodríguez y Mariana Nieto

🧩 Descripción General
Este proyecto es una aplicación de escritorio en Java (Swing) que permite gestionar una Pokédex almacenada en una base de datos Oracle.
Incluye:

Inicio de sesión con usuario SQL

Menú principal

Búsqueda avanzada de Pokémon

Modificación y eliminación

Registro de nuevos Pokémon

Conexión directa a Oracle mediante JDBC

Interfaz gráfica completa con varias ventanas

El objetivo es ofrecer una herramienta sencilla, visual y funcional para interactuar con la base de datos sin necesidad de usar SQL Developer.

🏗️ Arquitectura del Proyecto
src/
 ├── App/
 │    └── Métodos.java
 ├── Conexion/
 │    └── ConexionMySQL.java
 └── pokemon/
      ├── pagina_1.java
      ├── pagina_2.java
      ├── pagina_3.java
      ├── pagina_4.java
      ├── pagina_6.java
App.Métodos
Contiene toda la lógica de negocio:

Conexión y desconexión

Añadir Pokémon

Buscar Pokémon

Modificar Pokémon

Eliminar Pokémon

Mostrar resultados

Conexion.ConexionMySQL
Clase encargada de:

Registrar el driver Oracle

Crear la conexión JDBC

Ejecutar SELECT

Ejecutar INSERT / UPDATE / DELETE

Paquete pokemon
Contiene todas las ventanas Swing:

pagina_1 → Login

pagina_2 → Menú principal

pagina_3 → Buscador

pagina_4 → Modificar / Eliminar

pagina_6 → Crear Pokémon

🖥️ Flujo de la Aplicación
pagina_1  
El usuario introduce su usuario SQL y se intenta conectar a Oracle.

pagina_2  
Menú principal con tres opciones:

Buscar Pokémon

Modificar / Eliminar

Crear Pokémon

pagina_3  
Buscador con filtros por:

Nombre

Tipo

ID
Muestra resultados en un JTextArea con scroll.

pagina_4  
Permite:

Modificar el nombre de un Pokémon

Eliminar un Pokémon (con confirmación)

pagina_6  
Formulario completo para registrar un Pokémon:

Stats

Tipos

Doble tipo opcional

Chuleta de tipos centrada y formateada

🗄️ Base de Datos Oracle
El proyecto trabaja con las tablas:

pokemon

poke_type

TYPE

La conexión se realiza mediante:
jdbc:oracle:thin:@localhost:1521/XEPDB1

El usuario se introduce en la primera ventana.

🔧 Funcionalidades Técnicas Destacadas
Uso de JDBC para Oracle

Ventanas Swing con layout absoluto

Uso de hilos para evitar congelar la interfaz durante búsquedas

StringBuilder para formatear resultados

Manejo de excepciones y mensajes de error

Separación clara entre:

Lógica (Métodos)

Conexión (ConexionMySQL)

Interfaz (páginas)

🎨 Interfaz de Usuario
Ventanas limpias y organizadas

Botones grandes y centrados

Colores temáticos Pokémon

Chuleta de tipos con fuente monoespaciada

Scroll para resultados

Mensajes emergentes (JOptionPane)

🚀 Ejecución
1. Abrir el proyecto en Eclipse o IntelliJ

2. Asegurar que ojdbc17.jar está añadido al Build Path

3. Iniciar la aplicación ejecutando:
   pagina_1.main()
4. Introducir usuario SQL válido

5. Navegar por el menú

🛡️ Requisitos
Java 17+

Oracle Database XE / 21c

Driver JDBC ojdbc17.jar

XAMPP no es necesario (el proyecto usa Oracle, no MySQL)

📌 Mejoras Futuras
Validación avanzada de campos

Mostrar sprites de Pokémon

Exportar resultados a CSV

Añadir paginación en la búsqueda

Implementar un sistema de roles

Ampliación de la BD

Implementación de BD en la nube.
