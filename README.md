# ProcesamientoTransaccionesBancarias

Este proyecto implementa un sistema de procesamiento de transacciones bancarias utilizando Java, RabbitMQ y APIs REST.

El objetivo es simular cómo funcionan muchos sistemas bancarios modernos, donde las transacciones no se procesan directamente en un solo sistema, sino que se envían a colas de mensajes para ser procesadas posteriormente por otros servicios.

El proyecto utiliza una arquitectura Producer–Consumer, donde un servicio genera mensajes y otro los consume para procesarlos.

---

# 1. Arquitectura del Sistema: 

El sistema está compuesto por dos aplicaciones principales:

- Producer: Obtiene las transacciones desde una API y las envía a RabbitMQ.

- Consumer: Escucha las colas de RabbitMQ, procesa las transacciones y las envía a otra API.

---

# 2. Tecnologías Utilizadas: 

- Java
- Maven
- RabbitMQ
- HTTP Client
- Gson / Jackson (manejo de JSON)
- JDK 17

---

# 3. Funcionamiento del Producer:

El Producer se encarga de obtener las transacciones desde una API externa y enviarlas a RabbitMQ.

Proceso que realiza:

- Realiza una solicitud GET a una API que devuelve transacciones en formato JSON.
- Convierte el JSON en objetos de tipo Transaccion.
- Identifica el banco destino de cada transacción.
- Envía la transacción a la cola correspondiente en RabbitMQ.

Cada banco tiene su propia cola: BANRURAL, BAC, GYT, BI. 
Esto permite que las transacciones se distribuyan según el banco destino.

---

# 4. Funcionamiento del Consumer: 

El Consumer se encarga de escuchar las colas de RabbitMQ y procesar los mensajes recibidos.

Proceso que realiza:

- Se conecta a RabbitMQ.
- Escucha las colas de los bancos.
- Cuando llega una transacción:
- Convierte el JSON a objeto Java.
- Modifica algunos datos de la transacción.
- Envía la transacción procesada a una API mediante una solicitud POST.

En el Consumer se agrego información como:

- nombre del estudiante.
- carnet.
- identificador único de la transacción.

---

# 5. Uso de RabbitMQ: 

RabbitMQ funciona como un intermediario de mensajes entre Producer y Consumer.

---

# 6. Ejecución del Proyecto:

Para ejecutar el sistema se deben seguir los siguientes pasos:

1. Iniciar RabbitMQ

RabbitMQ debe estar ejecutándose localmente.

2. Ejecutar el Producer

El Producer obtendrá las transacciones y las enviará a las colas.

3. Ejecutar el Consumer

El Consumer escuchará las colas y procesará las transacciones.

---

# 7. Video Demostración: 

https://drive.google.com/file/d/1WIBeOTiEkXntZJgAbCXVbOEfUeZG-KfX/view?usp=sharing 
