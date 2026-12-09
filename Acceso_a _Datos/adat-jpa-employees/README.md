# adat-jpa-employees

Proyecto Maven + Hibernate 6.5 sobre la BD `employees` (MariaDB).

1. Importar el dump: `mariadb -u root -p < employees_completa.sql`
2. Crear usuario (o cambiar credenciales en pom.xml, hibernate.properties y persistence.xml):
   `CREATE USER 'profe'@'localhost' IDENTIFIED BY 'abc123'; GRANT ALL ON employees.* TO 'profe'@'localhost';`
3. Eclipse: Import > Existing Maven Projects. Al compilar, `hbm2java` regenera las entidades en `src/main/java/model`
   (las vistas se excluyen en `hibernate.reveng.xml`). Despues comenta el bloque `<executions>` del pom.
4. Ejecutar `main.Main`.
