# Sistema de Domótica con Polimorfismo e Interfaces en Java

## Descripción

Este proyecto implementa un sistema de domótica que permite controlar diferentes dispositivos inteligentes desde un centro de control denominado `HubCentral`.

Utiliza **interfaces, polimorfismo y programación orientada a objetos** para administrar distintos artefactos mediante una interfaz común llamada `Controlable`.

El sistema incluye tres tipos de dispositivos:

- **Foco inteligente:** permite encender, apagar y regular el brillo entre 0% y 100%.
- **Aire acondicionado:** permite encender, apagar y establecer una temperatura entre 16 °C y 30 °C.
- **Persiana motorizada:** permite abrir, cerrar y establecer un porcentaje de apertura entre 0% y 100%.

Cada dispositivo interpreta los comandos de acuerdo con su propio funcionamiento, mientras que el hub central puede comunicarse con todos sin conocer sus clases concretas.

## Funcionamiento del programa

El programa realiza las siguientes operaciones:

1. Crea un objeto `HubCentral`.
2. Instancia un foco inteligente, un aire acondicionado y una persiana motorizada.
3. Registra los tres dispositivos en el hub mediante referencias de tipo `Controlable`.
4. Muestra los estados iniciales de los artefactos.
5. Envía el comando global `ENCENDER` a todos los dispositivos.
6. Envía el comando global `APAGAR`.
7. Ejecuta ajustes específicos para cada artefacto:
   - Foco: brillo al 85%.
   - Aire acondicionado: temperatura de 21 °C.
   - Persiana: apertura al 60%.
8. Muestra los estados finales de todos los dispositivos.

## Clases principales

| Clase | Responsabilidad |
|---|---|
| `Controlable` | Define la interfaz común que deben implementar todos los dispositivos. |
| `FocoInteligente` | Controla el encendido, apagado y brillo de un foco. |
| `AireAcondicionado` | Controla el encendido, apagado y temperatura del aire acondicionado. |
| `PersianaMotorizada` | Controla la apertura y el cierre de una persiana. |
| `HubCentral` | Registra dispositivos, distribuye comandos y consulta sus estados. |
| `Main` | Contiene el método principal y las pruebas del sistema. |

## Comandos disponibles

| Dispositivo | Comandos | Función |
|---|---|---|
| Foco | `ENCENDER` / `ACTIVAR` | Enciende el foco. |
| Foco | `APAGAR` / `DESACTIVAR` | Apaga el foco. |
| Foco | `BRILLO:85` | Ajusta el brillo al porcentaje indicado. |
| Aire acondicionado | `ENCENDER` / `ACTIVAR` | Enciende el equipo. |
| Aire acondicionado | `APAGAR` / `DESACTIVAR` | Apaga el equipo. |
| Aire acondicionado | `TEMP:21` | Establece la temperatura deseada. |
| Persiana | `ABRIR` / `ENCENDER` | Abre completamente la persiana. |
| Persiana | `CERRAR` / `APAGAR` | Cierra completamente la persiana. |
| Persiana | `APERTURA:60` | Establece el porcentaje de apertura. |

Los valores numéricos fuera de los límites permitidos se ajustan automáticamente al mínimo o máximo correspondiente.

## Resultados esperados

### 1. Estado inicial

Al iniciar el programa, los dispositivos se encuentran en los siguientes estados:

| Dispositivo | Estado | Configuración |
|---|---|---|
| Living Principal | APAGADO | Brillo: 75% |
| Dormitorio | APAGADO | Temperatura: 24 °C |
| Ventanal Balcón | CERRADA | Apertura: 0% |

### 2. Comando global: ENCENDER

El hub envía el comando `ENCENDER` a todos los dispositivos.

- El foco se enciende con un brillo del 75%.
- El aire acondicionado se enciende a 24 °C.
- La persiana se abre completamente al 100%.

### 3. Comando global: APAGAR

El hub envía el comando `APAGAR` a todos los dispositivos.

- El foco se apaga y conserva su brillo del 75%.
- El aire acondicionado se apaga y conserva los 24 °C.
- La persiana se cierra completamente al 0%.

### 4. Ajustes específicos

Se ejecutan comandos individuales para modificar la configuración de cada dispositivo:

| Dispositivo | Comando | Resultado |
|---|---|---|
| Living Principal | `BRILLO:85` | Encendido al 85%. |
| Dormitorio | `TEMP:21` | Encendido a 21 °C. |
| Ventanal Balcón | `APERTURA:60` | Apertura parcial del 60%. |

### 5. Estado final

<badge color="success">Resultado esperado</badge>

| Dispositivo | Estado final | Configuración |
|---|---|---|
| Living Principal | ENCENDIDO | Brillo: 85% |
| Dormitorio | ENCENDIDO | Temperatura: 21 °C |
| Ventanal Balcón | PARCIAL | Apertura: 60% |

## Conceptos de programación aplicados

- **Interfaces:** utilización de `Controlable` para definir un contrato común.
- **Polimorfismo:** el hub administra distintos dispositivos mediante referencias de tipo `Controlable`.
- **Implementación de interfaces:** cada artefacto proporciona su propia versión de `ejecutarAccion()`.
- **Encapsulamiento:** utilización de atributos privados para proteger el estado interno de cada dispositivo.
- **Colecciones:** utilización de `ArrayList` y `List` para almacenar los dispositivos.
- **Inmutabilidad de colecciones:** utilización de `Collections.unmodifiableList()` para impedir modificaciones externas a través de la lista devuelta.
- **Validación de comandos:** comprobación de comandos vacíos, desconocidos y valores numéricos inválidos.
- **Manejo de excepciones:** utilización de `try-catch` para controlar errores al interpretar valores numéricos.
- **Constantes y límites:** control de los rangos permitidos para el brillo, la temperatura y la apertura.

## Tecnologías utilizadas

- Lenguaje: Java.
- Versión mínima: Java 11.
- Entorno de desarrollo: IntelliJ IDEA.
- Colecciones: `ArrayList`, `List` y `Collections`.
- Programación orientada a objetos (POO).

## Ejecución del proyecto

<img width="543" height="593" alt="image" src="https://github.com/user-attachments/assets/8a6fe58e-ce6b-469c-9f33-13935cf3504a" />

## Estructura del proyecto

```text
SistemaDomotica/
├── src/
│   └── SistemaDomotica/
│       ├── Controlable.java
│       ├── FocoInteligente.java
│       ├── AireAcondicionado.java
│       ├── PersianaMotorizada.java
│       ├── HubCentral.java
│       └── Main.java
└── README.md
```

## Objetivo del ejercicio

Aplicar interfaces y polimorfismo mediante un sistema de domótica capaz de controlar diferentes dispositivos desde un único centro de administración.

El ejercicio demuestra cómo una interfaz permite establecer comportamientos comunes para objetos diferentes, evitando que el controlador central dependa de las clases concretas de cada dispositivo.
