# 🏥 ms-alertas-consumer-db

Microservicio encargado de consumir mensajes desde RabbitMQ y persistir alertas médicas en una base de datos Oracle.

---

## 📌 Arquitectura del sistema

Este microservicio forma parte de una arquitectura basada en eventos:


ms-alertas (producer)
↓
RabbitMQ (exchange + queue)
↓
ms-alertas-consumer-db
↓
Oracle Cloud Database


---

## ⚙️ Funcionalidad

- Consume mensajes desde RabbitMQ
- Deserializa mensajes tipo `AlertaMessage`
- Convierte el mensaje en entidad `Alertas`
- Persiste la alerta en Oracle DB
- Marca el estado inicial como `RECIBIDA`
- Registra logs de recepción en consola

---

## 📩 Estructura del mensaje

```json
{
  "pacienteId": 1,
  "mensaje": "Paciente con frecuencia cardíaca elevada"
}
🧠 Flujo de procesamiento
El productor envía un evento a RabbitMQ
RabbitMQ enruta el mensaje al consumidor
El consumidor recibe el mensaje automáticamente
Se imprime el evento en consola
Se guarda en Oracle Database
Se confirma la persistencia del registro
🧱 Tecnologías utilizadas
Java 17
Spring Boot
Spring Data JPA
Spring AMQP (RabbitMQ)
Oracle Cloud Database
Docker (opcional)
🐇 Configuración RabbitMQ
spring.rabbitmq.host=rabbitmq
spring.rabbitmq.port=5672
spring.rabbitmq.username=guest
spring.rabbitmq.password=guest
🗄️ Configuración Base de Datos
spring.datasource.url=jdbc:oracle:thin:@oracle-db:1521/XEPDB1
spring.datasource.username=USER_ALERTAS
spring.datasource.password=1234
spring.datasource.driver-class-name=oracle.jdbc.OracleDriver
📦 Estructura del proyecto
com.alertas.ms_alertas
│
├── config        → Configuración RabbitMQ
├── consumer      → Listener de mensajes
├── dto           → AlertaMessage
├── model         → Entidad Alertas
├── repository    → Acceso a Oracle DB
└── MsAlertasApplication
🚀 Ejecución
./mvnw spring-boot:run

o

java -jar target/ms-alertas-0.0.1-SNAPSHOT.jar
📊 Resultado esperado
Evento recibido: flujo end to end
Alerta almacenada para paciente 1
👨‍💻 Notas finales

Este microservicio forma parte de un sistema distribuido de alertas médicas basado en RabbitMQ, diseñado para procesamiento asíncrono, trazabilidad y persistencia de eventos clínicos.