🛒 Simulación de Cobro en un Supermercado
Programación Concurrente – Caso de Estudio
📘 Descripción General

Este proyecto implementa una simulación realista del proceso de cobro en un supermercado, utilizando técnicas de programación concurrente en Java.
El objetivo es modelar cómo múltiples cajeras atienden a varios clientes al mismo tiempo, procesando productos, midiendo tiempos de servicio y generando un reporte final detallado.

Esta implementación está basada en los lineamientos proporcionados en el documento Caso_de_Estudio.pdf, donde se describe el entorno a simular y los requisitos funcionales del sistema.

🧩 ¿Qué simula este proyecto?

El sistema reproduce:

👩‍💼 Cajeras trabajando en paralelo

Cada cajera es un hilo independiente, capaz de atender clientes de manera simultánea.

🧑‍🛒 Clientes con productos

Cada cliente contiene una lista de productos con:

Nombre

Precio

Tiempo de procesamiento (simulado con Thread.sleep)

🧵 Concurrencia real

Uso de BlockingQueue para la cola de atención

Uso de ExecutorService para gestionar hilos de cajeras

Reportes sincronizados mediante ReportCollector

📊 Cálculos realizados

El sistema genera:

Tiempo por producto

Tiempo total por cliente

Cajera que atendió cada compra

Total recaudado

Tiempo real global del sistema (wall-clock)

🏗️ Arquitectura del Sistema

El proyecto está organizado en cinco clases principales:

🔹 1. Product

Representa un único producto con:

Nombre

Precio

Tiempo de procesamiento (ms)

🔹 2. Customer

Modelo de cliente que incluye:

ID autogenerado

Nombre

Lista de productos

Cálculo de costo total

Cálculo de tiempo total simulado

🔹 3. Cashier (Runnable)

Simula el comportamiento de una cajera:

Toma clientes de la cola

Procesa uno a uno sus productos

Registra un informe de servicio

Ejecuta en un hilo del pool

🔹 4. ReportCollector

Componente central de recolección que guarda:

Logs detallados de atención

Total recaudado

Tiempo simulado de productos

Tiempo real del proceso

🔹 5. SupermarketSimulation (Main)

Responsable de:

Crear clientes y cajeras

Ejecutar la simulación

Medir tiempos globales

Mostrar los reportes finales en consola

🛠️ Tecnologías Utilizadas

☕ Java 8+

🔀 Concurrencia con Threads

🧵 ExecutorService

📦 BlockingQueue

🔢 AtomicInteger

▶️ Cómo Ejecutar el Proyecto en NetBeans

Sigue estos pasos para ejecutar correctamente la simulación:

✅ 1. Clonar el repositorio

Desde NetBeans:

Ve a Team → Git → Clone…

En Repository URL, pega:

https://github.com/CamiloLezcanoUdea/Supermarket


Clic en Next → Next → Finish

NetBeans descargará automáticamente el proyecto.

✅ 2. Abrir el proyecto

Ve a
File → Open Project

Selecciona el proyecto clonado

Clic en Open Project

✅ 3. Configurar la clase principal

Clic derecho sobre el proyecto → Properties

Ve a Run

En Main Class, selecciona:

SupermarketSimulation


Aceptar

🎬 4. Ejecutar

En NetBeans:

👉 Presiona Shift + F6
o
👉 Clic derecho sobre SupermarketSimulation.java → Run File

¡Y la simulación iniciará en la consola del IDE!

📌 Ejemplo de salida en consola
=== DETALLE DE PROCESOS ===
Cajera #1 atiende Ana (id=1)
  Producto: Pan, Precio: $1.50, Tiempo: 200 ms
  Producto: Leche, Precio: $2.00, Tiempo: 300 ms
  Producto: Huevos, Precio: $3.20, Tiempo: 250 ms
  Tiempo acumulado productos: 750 ms
  Tiempo real de cobro por cliente: 751.23 ms
  Costo total del cliente: $6.70

=== RESUMEN ===
Total recaudado: $XX.XX
Suma tiempos simulados (ms): YYYY ms
Suma tiempos medidos por cliente (ms): ZZZZ ms
Tiempo real total (wall-clock): WWWW ms
