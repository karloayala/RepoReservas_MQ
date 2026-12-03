# Reserva de Hotel Corporativa - Spring Boot & Apache Artemis

Implementación individual de envío (Productor) y recepción (Consumidor) de mensajes en una cola MQ usando **Spring Boot**, **Gradle** y **Apache Artemis**.

---

##  Requisitos Previos

* **Java 21** instalado y configurado en el `PATH`.
* **Docker** (Docker Desktop en Windows/macOS o Docker Engine en Linux).
* **Podman** (Podman en Windows/macOS o Podman en Linux).
* **Visual Studio Code** (con las extensiones *Extension Pack for Java* y *Spring Boot Extension Pack*) o cualquier terminal con Gradle.
* Una herramienta para probar peticiones HTTP (**Postman**, **Thunder Client**, **Insomnia** o `curl`).

---

##  Estructura del Mensaje (DTOs)

El sistema transmite un mensaje de tipo **Reserva de Hotel Corporativa**, compuesto por una cabecera y un listado de habitaciones:

1. **Cabecera (`ReservaCorporativaDTO`)**:
   * `empresaSolicitante` (`String`): Nombre de la empresa que realiza la reserva.
   * `codigoCentroCostos` (`String`): Código contable o centro de costos asignado.
   * `fechaCheckIn` (`LocalDate`): Fecha de ingreso en formato `YYYY-MM-DD`.
   * `habitaciones` (`List<DetalleHabitacionDTO>`): Listado de habitaciones solicitadas.

2. **Ítem del listado (`DetalleHabitacionDTO`)**:
   * `tipoHabitacion` (`String`): Categoría de la habitación (ej. Suite Ejecutiva, Doble Superior).
   * `cantidadNoches` (`int`): Número de noches de estadía.
   * `nombreHuesped` (`String`): Nombre del colaborador alojado.
   * `tarifaPorNoche` (`double`): Costo por noche de la habitación.

---

##  Pasos de Ejecución

### 1. Levantar el broker Apache Artemis con Docker
Abre una terminal y ejecuta uno de los siguientes comandos para iniciar Artemis:

```bash
docker run -d --name artemis-mq -e ARTEMIS_USER=artemis -e ARTEMIS_PASSWORD=artemis -p 61616:61616 -p 8161:8161 apache/activemq-artemis:latest-alpine
podman run -d --name artemis-mq -e ARTEMIS_USER=artemis -e ARTEMIS_PASSWORD=artemis -p 61616:61616 -p 8161:8161 docker.io/apache/activemq-artemis:latest-alpine
```

* **Puerto JMS/TCP (Spring Boot):** `61616`
* **Consola web de administración:** [http://localhost:8161](http://localhost:8161)
  * **Usuario:** `artemis`
  * **Contraseña:** `artemis`

*(Si ya creaste el contenedor anteriormente y está detenido, solo ejecútalo con `docker start artemis-mq` o `podman start artemis-mq`).*

---

### 2. Ejecutar la aplicación Spring Boot
Desde la raíz del proyecto en la terminal de Visual Studio Code:

* **En Windows (PowerShell / CMD):**
  ```powershell
  .\gradlew.bat bootRun
  ```

* **En Linux / macOS / Git Bash:**
  ```bash
  ./gradlew bootRun
  ```

También puedes abrir la clase `DemoreservaApplication.java` en Visual Studio Code y presionar el botón **Run**.

Espera a que la consola indique que la aplicación inició en el puerto `8080` y se conectó correctamente a Artemis.

---

### 3. Probar el envío y recepción de mensajes

Envía una petición HTTP **`POST`** a:
```text
http://localhost:8080/api/reservas/enviar
```

#### Ejemplo de cuerpo JSON (`Content-Type: application/json`):
```json
{
  "empresaSolicitante": "Minera del Sur Perú S.A.",
  "codigoCentroCostos": "CC-GER-2026-04",
  "fechaCheckIn": "2026-12-18",
  "habitaciones": [
    {
      "tipoHabitacion": "Suite Ejecutiva",
      "cantidadNoches": 4,
      "nombreHuesped": "Ing. Roberto Huamán",
      "tarifaPorNoche": 195.00
    },
    {
      "tipoHabitacion": "Doble Ejecutiva",
      "cantidadNoches": 4,
      "nombreHuesped": "Lic. Gabriela Salas",
      "tarifaPorNoche": 140.00
    },
    {
      "tipoHabitacion": "Simple Estándar",
      "cantidadNoches": 3,
      "nombreHuesped": "Tec. Jorge Chávez",
      "tarifaPorNoche": 95.50
    }
  ]
}
```
