# LiterAlura 📚

**LiterAlura** es una aplicación de consola desarrollada en **Java 21** con **Spring Boot 3.5.4** que permite gestionar libros y autores utilizando la API [Gutendex](https://gutendex.com/books/) y persistencia en **PostgreSQL**.

La aplicación ofrece un menú interactivo para buscar libros por título, listar libros y autores, consultar autores vivos en un año determinado y filtrar libros por idioma.
````
================================================================
Bienvenido(a) a LiterAlura: Aplicación de gestión de libros.
================================================================

================= MENÚ PRINCIPAL =================
1. Buscar libro por título.
2. Listar libros registrados.
3. Listar autores registrados.
4. Listar autores vivos en un determinado año.
5. Listar libros por idioma.
6. Salir.
==================================================
Por favor, ingrese una opción: 
````

Se ingresa el número correspondiente a la opción deseada.<br>
Se muestran mensajes claros si no hay resultados o si se ingresan valores inválidos.

En el menú inicial se muestra error si:

- Se ingresa un número que no está en el menú:
````
==================================================
Por favor, ingrese una opción: 0
==================================================
Opción inválida.
````

- Se ingresa un valor inválido:
 ````
 ==================================================
 Por favor, ingrese una opción: ert
 Ingrese un número válido:
 ````


---

## Funcionalidades

1. **Buscar libro por título**:
    - La aplicación consulta la API Gutendex con el título ingresado por el usuario:
   ````
   ==================================================
   Por favor, ingrese una opción: 1
   ==================================================
   Ingrese el título del libro: quijote
   ````

    - Si el libro es encontrado se agrega a la base de datos y se muestra el mensaje:
   ````
   --------------------------------------------------
   ¡ Libro encontrado y agregado a la base de datos !
   --------------------------------------------------
   ---------------------- LIBRO ----------------------
   Título: "Título del libro"
   Autor: "Nombre del autor"
   Idioma: "Sigla del idioma (EJ: es)"
   Descargas: "Número de descargas"
   --------------------------------------------------
   ````
    - Si el libro no se encuentra se muestra el mensaje:
   ````
   --------------------------------------------------
   No se encontró ningún libro con el título buscado.
   --------------------------------------------------
   ````
    - No permite agregar libros duplicados y se muestra el mensaje:
   ````
   ---------------------- LIBRO ----------------------
   Título: "Título del libro"
   --------------------------------------------------
   ¡ Libro existente en la base de datos !
   No puede agregarse el mismo libro más de una vez.
   --------------------------------------------------
   ````

2. **Listar libros registrados**: Muestra todos los libros guardados en la base de datos.:
   ````
   ==================================================
   Por favor, ingrese una opción: 2
   ==================================================

   ---------------------- LIBRO ----------------------
   Título: Don Quijote .
   Autor: Cervantes Saavedra, Miguel de .
   Idioma: es .
   Descargas: 26848.
   --------------------------------------------------

   ---------------------- LIBRO ----------------------
   Título: Pride and Prejudice .
   Autor: Austen, Jane .
   Idioma: en .
   Descargas: 62904.
   --------------------------------------------------
   ````

3. **Listar autores registrados**: Muestra todos los autores guardados, evitando mostrar `null` en años de nacimiento o fallecimiento:
   ````
   ==================================================
   Por favor, ingrese una opción: 3
   ==================================================

   ---------------------- AUTOR ----------------------
   Cervantes Saavedra, Miguel de
   (n. 1547 - f. 1616)
   --------------------------------------------------

   ---------------------- AUTOR ----------------------
   Austen, Jane
   (n. 1775 - f. 1817)
   --------------------------------------------------

   ---------------------- AUTOR ----------------------
   Jacobus, de Voragine
   (n. No disponible - f. 1298)
   --------------------------------------------------
   ````

4. **Listar autores vivos en un año determinado**: El usuario ingresa un año, y se muestran los autores vivos en ese año:
   ````
   ================================================
   Por favor, ingrese una opción: 4
   ================================================
   Ingrese el año: 1850
   ================================================
   ----------------- Autor -----------------
   Nombre: Autor Ejemplo
   (n. 1800 - f. 1870)
   --------------------------------------------------
   ````

   Mensaje si no se encuentran autores:
   ````
   --------------------------------------------------
   No se encontraron autores vivos en el año XXXX.
   --------------------------------------------------
   ````

5. **Listar libros por idioma**: Permite filtrar libros por idioma (`ES`, `EN`, `FR`, `PT`).
   Valida entradas vacías o incorrectas.
   ````
   ==================================================
   Por favor, ingrese una opción: 5
   ==================================================
   Ingrese las siglas del idioma de su preferencia:
   ES - Español;
   EN - Inglés;
   FR - Francés;
   PT - Portugués;
   ================================================
   |
   ================================================
   ````
    - Si encuentra libros con el idioma indicado:
   ````
   ================================================
   es
   ================================================

   ---------------------- LIBRO ----------------------
   Título: Don Quijote .
   Autor: Cervantes Saavedra, Miguel de .
   Idioma: es .
   Descargas: 26848.
   --------------------------------------------------

   ---------------------- LIBRO ----------------------
   Título: En el fondo del abismo: La justicia infalible .
   Autor: Ohnet, Georges .
   Idioma: es .
   Descargas: 200.
   --------------------------------------------------
   ````
    - Si NO encuentra libros con el idioma indicado:
   ````
   ================================================
   pt
   ================================================

   --------------------------------------------------------
   No se encontraron libros en el idioma Portugués (PT).
   --------------------------------------------------------
   ````
    - Si el usuario presiona enter con el campo vacío:
   ````
   ================================================

   ================================================
   No ingresó ningún idioma. Intente nuevamente.
   ================================================
   ````
    - Si el usuario escribe al go distinto a las 4 opciones de idioma:
   ````
   ================================================
   ert
   ================================================
   Idioma no válido.
   Solo se permite: ES, EN, FR, PT.
   ================================================
   ````
   ### (*) Después de cada respuesta, se muestra el menú principal nuevamente.

6. **Salir**: Se sale de la aplicación:
   ````
   ==================================================
   Por favor, ingrese una opción: 6
   ==================================================
   Saliendo de la aplicación...
   Esperamos que haya disfrutado de la experiencia.
   ¡Hasta pronto!
   ==================================================
   ````

---

## 📂 Estructura del proyecto

```text
literalura/
├── .idea
├── .mvn
├── src/
│ ├── main/
│ │ ├── java/
│ │ │ └── com/
│ │ │ └── aluracursos/
│ │ │ └── literalura/
│ │ │ ├── LiteraluraApplication.java # Clase principal (Spring Boot)
│ │ │ │
│ │ │ ├── modelo/
│ │ │ │ ├── Autor.java # Entidad Autor
│ │ │ │ └── Libro.java # Entidad Libro
│ │ │ │
│ │ │ ├── repositorio/
│ │ │ │ ├── AutorRepository.java # Interface JPA para Autor
│ │ │ │ └── LibroRepository.java # Interface JPA para Libro
│ │ │ │
│ │ │ ├── servicio/
│ │ │ │ ├── AutorService.java # Lógica de negocio de autores
│ │ │ │ ├── LibroService.java # Lógica de negocio de libros
│ │ │ │ └── GutendexService.java # Cliente HTTP para API Gutendex
│ │ │ │
│ │ │ └── util/
│ │ │ └── Consola.java # Utilidad para leer entradas de consola
│ │ │
│ │ └── resources/
│ │ └── application.properties # Configuración de Spring Boot
│ │ 
│ │
│ └── test/
│  └── java/
│   └── com.aluracursos.literalura
│    └── LiteraluraApplicationTests.java # Prueba de arranque de Spring Boot
│      
├── target  
├── .env
├── .gitignore
├── .gitattributes
├── HELP.md
├── mvnw
├── mvnw.cmd
├── pom.xml
└── readme.md
```
---

## 🛠 Requisitos

- Java 21
- Spring Boot 3.5.4
- PostgreSQL
- Maven
- Conexión a Internet (para consultar la API Gutendex)
---
##  🔧 ¿Como utilizar la aplicación?

### 1. Clonar el repositorio:
   ````
   bash

   git clone https://github.com/<tu-usuario>/literalura.git
   cd literalura
   ````
### 2. Crear y configurar un archivo `.env` con las credenciales de su base de datos.

En la raíz del proyecto:

```env
DB_URL=jdbc:postgresql://localhost:5432/literalura
DB_USER=postgres
DB_PASS=admin (Ejemplo)
```
Ajuste DB_URL, DB_USER y DB_PASS según su instalación de PostgreSQL.

### 3. Ignorar .env en Git
Agregue .env al .gitignore:
```
bash

.env
```

### 4. Configuración en application.properties
```
properties

spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USER}
spring.datasource.password=${DB_PASS}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.format_sql=false
```
Spring Boot leerá automáticamente las variables definidas en .env o en las variables de entorno del sistema.

### 5. Configuración de la base de datos

Acceda a PostgreSQL y cree la base de datos:
```
sql

CREATE DATABASE literalura;
```
Otorgue privilegios al usuario que usará:
```
sql

GRANT ALL PRIVILEGES ON DATABASE literalura TO postgres;
```

## 6. Ejecutar la aplicación
Desde terminal
````
bash

mvn spring-boot:run
````

## 7. Seguir las instrucciones del menú interactivo en consola:

````
================ MENÚ PRINCIPAL ================
1. Buscar libro por título.
2. Listar libros registrados.
3. Listar autores registrados.
4. Listar autores vivos en un determinado año.
5. Listar libros por idioma.
6. Salir.
================================================
Por favor, ingrese una opción:
````
# Autor
### Desarrollado por Jaime Lira García como ejercicio educativo de Oracle ONE con Alura Latam, para aprender a realizar solicitudes a una API de libros, a manipular datos JSON, guardarlos en una base de datos y, finalmente, a filtrar y mostrar los libros y autores de interés.