# LiterAlura 📚

Aplicación de gestión de libros basada en Spring Boot y PostgreSQL.  
Permite buscar libros por título desde la API Gutendex, registrar libros y autores en la base de datos, y mostrar estadísticas y listados de libros y autores.

---

## 🚀 Funcionalidades

1. **Buscar libro por título**: Busca en la API Gutendex y registra el libro y su autor en la base de datos.
2. **Listar libros registrados**: Muestra todos los libros guardados en la base de datos.
3. **Listar autores registrados**: Muestra todos los autores guardados.
4. **Listar autores vivos en un año determinado**: Permite buscar autores que estaban vivos en un año dado.
5. **Listar libros por idioma**: Filtra libros por idioma (`ES`, `EN`, `FR`, `PT`).

> La aplicación valida entradas inválidas y evita duplicados.

---

## 🛠 Requisitos

- Java 21
- Spring Boot 3.5.4
- PostgreSQL
- Maven

---
## 📂 Estructura del proyecto
````
literalura/
├── .gitignore
├── .env.example
├── pom.xml
├── README.md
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
│ │ ├── application.properties # Configuración de Spring Boot
│ │ └── banner.txt (opcional)
│ │
│ └── test/
│ └── java/
│ └── com/
│ └── aluracursos/
│ └── literalura/
│ └── LiteraluraApplicationTests.java # Prueba de arranque de Spring Boot

````
---
## 🔧 Configuración de la base de datos

### 1. Crear archivo `.env`

En la raíz del proyecto:

```env
DB_USER=postgres
DB_PASS=admin
```
Ajusta DB_USER y DB_PASS según tu instalación de PostgreSQL.

### 2. Ignorar .env en Git
   Agrega .env a tu .gitignore:
```
bash

.env
```
Si lo subiste previamente, elimínalo del control de versiones:
```
bash

git rm --cached .env
git commit -m "Eliminar .env del repositorio"
git push
```

### 3. Configuración en application.properties
```
properties

spring.datasource.url=jdbc:postgresql://localhost:5432/literalura
spring.datasource.username=${DB_USER}
spring.datasource.password=${DB_PASS}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```
Spring Boot leerá automáticamente las variables definidas en .env o en las variables de entorno del sistema.

## Crear la base de datos
Accede a PostgreSQL y crea la base de datos:
```
sql

CREATE DATABASE literalura;
```
Otorga privilegios al usuario que usarás:
```
sql

GRANT ALL PRIVILEGES ON DATABASE literalura TO postgres;
```

## Ejecutar la aplicación
Desde terminal (Linux/macOS):
```
bash

export DB_USER=postgres
export DB_PASS=admin
./mvnw spring-boot:run
```
Desde PowerShell (Windows):
```
powershell

$env:DB_USER="postgres"
$env:DB_PASS="admin"
./mvnw spring-boot:run
```
Alternativamente, configura estas variables en tu IDE (IntelliJ, Eclipse).

## 📋 Menú de la aplicación

Al iniciar, verás el siguiente menú:

![img.png](img.png)

Ingresa el número correspondiente a la opción deseada.
Se muestran mensajes claros si no hay resultados o si se ingresan valores inválidos.

## 💡 Ejemplo de ejecución
1. Buscar libro por título.

![img_1.png](img_1.png)


