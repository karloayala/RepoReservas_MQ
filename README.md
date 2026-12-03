# Reserva de Hotel Corporativa - Spring Boot & RabbitMQ

Implementación individual de envío (Productor) y recepción (Consumidor) de mensajes en una cola MQ usando **Spring Boot**, **Gradle** y **RabbitMQ**.

---

## 📋 Requisitos Previos

* **Java 21** instalado y configurado en el `PATH`.
* **Docker** (Docker Desktop en Windows/macOS o Docker Engine en Linux).
* **Visual Studio Code** (con las extensiones *Extension Pack for Java* y *Spring Boot Extension Pack*) o cualquier terminal con Gradle.
* Una herramienta para probar peticiones HTTP (**Postman**, **Thunder Client**, **Insomnia** o `curl`).

---

## 🏗️ Estructura del Mensaje (DTOs)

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

## 🚀 Pasos de Ejecución

### 1. Levantar el broker RabbitMQ con Docker
Abre una terminal y ejecuta el siguiente comando para iniciar RabbitMQ con su interfaz web de administración:

```bash
docker run -d --name rabbitmq-mq -p 5672:5672 -p 15672:15672 rabbitmq:3-management
```

* **Puerto AMQP (Spring Boot):** `5672`
* **Panel Web de Administración:** [http://localhost:15672](http://localhost:15672)
  * **Usuario:** `guest`
  * **Contraseña:** `guest`

*(Si ya creaste el contenedor anteriormente y está detenido, solo ejecútalo con `docker start rabbitmq-mq`).*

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

Espera a que la consola indique que la aplicación inició en el puerto `8080` y se conectó correctamente a RabbitMQ.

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

#### Prueba rápida desde terminal (`curl`):
```bash
curl -X POST http://localhost:8080/api/reservas/enviar \
  -H "Content-Type: application/json" \
  -d '{"empresaSolicitante":"Minera del Sur Perú S.A.","codigoCentroCostos":"CC-GER-2026-04","fechaCheckIn":"2026-12-18","habitaciones":[{"tipoHabitacion":"Suite Ejecutiva","cantidadNoches":4,"nombreHuesped":"Ing. Roberto Huamán","tarifaPorNoche":195.00},{"tipoHabitacion":"Doble Ejecutiva","cantidadNoches":4,"nombreHuesped":"Lic. Gabriela Salas","tarifaPorNoche":140.00},{"tipoHabitacion":"Simple Estándar","cantidadNoches":3,"nombreHuesped":"Tec. Jorge Chávez","tarifaPorNoche":95.50}]}'
```

---

## ✅ Verificación de Resultados

1. **Respuesta HTTP:** El endpoint devolverá estado `200 OK` con el mensaje `Reserva enviada a la cola MQ.`.
2. **Consola de la aplicación:**
   * El **Productor** imprimirá la confirmación del envío de la empresa solicitante.
   * El **Consumidor** (`@RabbitListener`) recibirá el mensaje desde la cola `cola.reserva.corporativa`, imprimirá cada habitación con su subtotal y mostrará el monto total calculado.
3. **Panel de RabbitMQ:** En [http://localhost:15672/#/queues](http://localhost:15672/#/queues) podrás visualizar la cola `cola.reserva.corporativa` y las gráficas de mensajes publicados y consumidos.

---

## 🛑 Detener el entorno al finalizar

1. Detén la aplicación Spring Boot en la terminal con `Ctrl + C`.
2. Detén el contenedor de RabbitMQ con:
   ```bash
   docker stop rabbitmq-mq
   ```