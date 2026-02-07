## Informe de pruebas

## Objetivo

Documentar resultados obtenidos durante la ejecución de las pruebas de rendimiento realizadas con JMeter.

## Resultados obtenidos

### Listener View Results Tree

Se visualiza el resultado de cada petición realizada individualmente durante la prueba de carga. Todas las peticiones se realizaron con éxito (check verde).

![Listener View Results Tree](images/listener-view-results-tree.png)


### Listener Summary Report

Se visualiza métricas globales de rendimiento durante la prueba de carga. Dichas métricas son: número de veces que se ejecutó cada request”, “tiempo promedio de respuesta”, “tiempos minimo y máximos”, “variabilidad de tiempo de respuesta”, “porcentaje de errores”, “cantidad de peticiones procesadas por segundo”, “volumen de datos transmitidos”.

![Listener Summary Report](images/listener-summary-report.png)

### Apache JMeter Report

![Apache JMeter Report](images/apache-jmeter-report.png)

### APDEX (Application Performance Index)

Se visualiza el índice APDEX obtenido por cada endpoint evaluado durante la prueba de rendimiento. Se tiene configurado un umbral de Tolerancia (T) de 500 ms y un umbral de frustración (F) de 1.5 segundos. En cada uno de los resultados se ha obtenido un APDEX de 1.000, que significa que el 100% de todas las peticiones fueron satisfactorias bajo el escenario de carga ejecutado.

![APDEX](images/apdex.png)

- Umbral de Tolerancia (T): Tiempo máximo de respuesta que es considerado aceptable.
- Umbral de Frustración (F): Tiempo de respuesta a partir del cual es considerado inaceptable.

### Requests Summary

Se observa que el 100 % de las solicitudes se ejecutaron exitosamente (PASS), sin errores durante toda la prueba.

![Requests Summary](images/requests-summary.png)


### Resumen Estadístico de Rendimiento

Se observa un resumen estadístico completo del rendimiento total y por cada tipo de petición realizada durante la prueba de carga. Se evidencia que el sistema soporta la carga sin errores, con tiempos de respuesta bajos y estables bajo el escenario de prueba ejecutado. A continuación, se detalla el resultado obtenido.


#### Executions (Carga ejecutada)
- **#Samples:** Se ejecutaron 1750 en total (7 endpoints x 250 ejecuciones cada uno)
- **FAILS / Error %:** Se obtuvo 0 fallos y 0.00% de error, lo que significa que todas las peticiones se ejecutaron con éxito durante la prueba.

#### Response Times (Tiempo de respuesta en milisegundos)

- **Average:** Se destaca que la solicitud de “Login” presenta el mayor tiempo promedio de respuesta en comparación con los demás endpoints.
- **Min:** Se destaca que la solicitud de “Login” presenta el mayor valor mínimo observado.
- **Max:** Se destaca que la solicitud de “Login” presenta el mayor valor máximo observado.
- **Median:** El 50 % del total de las peticiones respondió en menos de 7 ms.
- **90th pct:** El 90 % del total de las peticiones respondió en menos de 267 ms.
- **95th pct:** El 95 % del total de las peticiones respondió en menos de 276 ms
- **99th pct:** El 99 % del total de las peticiones respondió en menos de 288 ms

#### Capacidad para procesar peticiones (Throughput)

- **Transactions/s:** Se obtuvo que el sistema puede procesar 83.90 peticiones, casi 84, por segundo bajo este escenario.

#### Tráfico de red (Network KB/sec)

- **Received:** Se destaca que el mayor volumen de datos recibidos proviene de la solicitud “GET Listar” Reservas.
- **Sent:** Se destaca que el mayor volumen de datos enviados proviene de “POST Reserva”

![Resumen Estadístico de Rendimiento](images/resumen-estadistico-rendimiento.png)