# Sistema de Gestión de Reservas: Consultorios Médicos Universitarios

## 1. Descripción del Proyecto
Este proyecto consiste en una API REST desarrollada para la gestión eficiente de citas en el servicio interno de salud de la universidad. El sistema permite administrar pacientes, doctores, especialidades, consultorios y citas médicas, garantizando la integridad de la información y optimizando el uso de los recursos físicos y humanos.

## 2. Stack Tecnológico
La solución ha sido construida bajo los estándares académicos definidos:
* **Lenguaje:** Java 21
* **Framework:** Spring Boot 4
* **Base de Datos:** PostgreSQL
* **Testing:** JUnit 5, Mockito, Testcontainers
* **Gestor de Dependencias:** Maven

## 3. Reglas de Negocio Implementadas
El sistema garantiza la consistencia de los datos mediante las siguientes reglas obligatorias:
* **Gestión de Citas:** No se permiten citas en fechas pasadas, ni el solapamiento de horarios para un mismo doctor o consultorio.
* **Validación de Estados:** Las transiciones de estado (SCHEDULED, CONFIRMED, COMPLETED, CANCELLED, NO_SHOW) siguen un flujo controlado para asegurar la trazabilidad.
* **Cálculo Automático:** El campo `endAt` es calculado por el sistema basado en la duración definida en el tipo de cita.

## 4. Diseño del Modelo de Datos
El diseño privilegia la modularidad y la integridad referencial:
* **Herencia con `@MappedSuperclass`:** Los atributos comunes (nombre, documento, email) se centralizan en la clase `Person`, permitiendo que `Doctor` y `Patient` sean entidades independientes.
* **Uso Estratégico de Enums:** Se aplican `Enums` con `@Enumerated(EnumType.STRING)` para garantizar la integridad de estados y categorías, evitando errores de tipado.
* **Consultorio (Office):** Diseñado para actuar como el nodo central entre doctores y citas, incluyendo atributos de capacidad y estado de mantenimiento para una gestión robusta.

## 5. Instrucciones de Ejecución
1. **Requisitos:** Asegúrate de tener instalado Java 21 y Docker (para Testcontainers).
2. **Configuración:** Configura las credenciales de PostgreSQL en tu archivo `application.properties`.
3. **Compilación:** Ejecuta `mvn clean install` para descargar dependencias y ejecutar las pruebas automáticas.
4. **Despliegue:** Inicia la aplicación con `mvn spring-boot:run`.

---
*Nota técnica: El modelo de datos implementa relaciones bidireccionales (`@OneToMany` / `@ManyToOne`) con `mappedBy` para asegurar la navegación eficiente entre entidades. Se han utilizado consultas JPQL y Query Methods optimizados para cumplir con los requisitos de agregación y reportes operativos exigidos. *
