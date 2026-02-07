# Pruebas de rendimiento para ReservaVehiculo

Este proyecto consiste en un API REST desarrollada con Spring Boot que permite gestionar la reserva de vehículos. Protege los endpoints con JWT y se implementa un sistema de roles para controlar el acceso a los recursos. Además, se han realizado pruebas de rendimiento utilizando JMeter para evaluar la capacidad de respuesta y la estabilidad del sistema bajo diferentes cargas.

## Tecnologías utilizadas

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- JWT (JSON Web Tokens)
- Base de datos MySQL
- Lombok
- JMeter (para pruebas de rendimiento)

## Arquitectura

El proyecto sigue una arquitectura en capas:
- Controller: exposición de endpoints REST
- Service: lógica de negocio
- Repository: acceso a datos
- Model: entidades del dominio
- Security: configuración de seguridad y gestión de JWT

## Ejecución del Proyecto

1. Clonar el repositorio

```bash
git clone https://github.com/jhonatanhuaman76/ReservaVehiculoJMeter.git
```

2. Configurar la base de datos MySQL y actualizar *application.yaml* con las credenciales correctas.

> Utilice el siguiente Script SQL: [Script SQL](docs/bd_script.sql)

3. Ejecutar el proyecto con Maven:
```bash
mvn spring-boot:run
```
4. Acceder a los endpoints utilizando herramientas como Postman o Insomnia.
> Ruta: http://localhost:9090/api/auth/login

> Asegúrese de generar un token JWT válido para acceder a los endpoints protegidos. Credenciales de acceso: `username: recep` y `password: jhona123`

## Ejecución de Pruebas de Rendimiento con JMeter

> **Nota: ** Asegurase de haber ejecutado el proyecto antes de ejecutar las pruebas de rendimiento.

1. Abrir JMeter y cargar el archivo de prueba ubicado en `docs/AutoReservas-Cibertec.jmx`.

2. Ir a *Configuración del CSV Data Set* y actualizar la ruta del archivo `docs/input.csv` con la ubicación correcta en su sistema.

3. Ejecutar la prueba y analizar los resultados utilizando los gráficos y reportes generados por JMeter.

> Si desea generar un reporte HTML puede usar el siguiente comando. 
> ```bash
> jmeter -n -t <RUTA-ARCHIVO-JMX> -l <ARCHIVO-JTL> -e -o <CARPETA-REPORTE>
> ```

## Documentación

- [Informe de Pruebas de Rendimiento](docs/informe-jmeter.md)

## Autor
- Jhonatan Huaman - [GitHub](https://github.com/jhonatanhuaman76)