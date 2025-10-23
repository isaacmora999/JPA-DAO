# fiadb-jpa
Proyecto Maven con JPA (Hibernate) y PostgreSQL.
Estructura:
- Entidades: Categoria, Libro
- Servicios: MyDao genérico que implementa ICRUD
- Conexión: src/main/resources/META-INF/persistence.xml

## Requisitos
- Java 17+
- Maven
- PostgreSQL con la base de datos creada: fiadb
- Usuario: postgre, contraseña: 1234

## Cómo ejecutar
1. Asegúrate de crear la DB:
   - `createdb -U postgre fiadb` (o usar pgAdmin)
2. Desde la carpeta del proyecto:
   - `mvn clean package`
   - `java -jar target/fiadb-jpa-1.0-SNAPSHOT-shaded.jar`
3. Verás en consola las operaciones CRUD de ejemplo.

Si quieres que adapte el proyecto (por ejemplo, usar Gradle, o cambiar hbm2ddl.auto), dime y lo ajusto.
