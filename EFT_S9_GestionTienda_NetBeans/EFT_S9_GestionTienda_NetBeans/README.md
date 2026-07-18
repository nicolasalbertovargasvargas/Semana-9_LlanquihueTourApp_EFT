# EFT Semana 9 – Sistema de Gestión de Tienda

## Descripción general del sistema

Prototipo de software modular orientado a objetos que representa y gestiona las
entidades clave de una tienda: **personas** (clientes, empleados y proveedores),
un **catálogo de productos** y las **órdenes de compra** generadas por los
clientes.

El sistema aplica los principios fundamentales de la Programación Orientada a
Objetos: **encapsulamiento**, **composición**, **herencia**, **polimorfismo**,
**interfaces**, **colecciones genéricas** y **manejo de excepciones
personalizadas**. Los datos de clientes y productos se cargan desde archivos
`.txt` mediante una clase utilitaria dedicada a la lectura de archivos.

Este prototipo no busca ser un sistema comercial final, sino una base técnica
que demuestra el dominio de los conceptos de POO trabajados durante el curso.

---

## Resumen de las clases principales

### Paquete `model`

| Clase | Descripción |
|---|---|
| `Rut` | Valida un RUT chileno mediante el algoritmo módulo 11. Lanza `RutInvalidoException` si el formato o el dígito verificador no son correctos. |
| `Direccion` | Representa una dirección física. Se relaciona con `Persona` por **composición**. |
| `Tarjeta` | Representa una tarjeta de pago. El número se almacena enmascarado. Se relaciona con `Cliente` por **composición**. |
| `Persona` | Superclase con atributos comunes: nombre, `Rut` y `Direccion` (composición). |
| `Cliente` | Subclase de `Persona`. Implementa `Registrable`. Contiene una `Tarjeta` (composición). |
| `Empleado` | Subclase de `Persona`. Implementa `Registrable`. Atributos: cargo, sueldo. |
| `Proveedor` | Subclase de `Persona`. Implementa `Registrable`. Atributos: empresa, rubro. |
| `Producto` | Implementa `Registrable` directamente (no extiende `Persona`). Incluye **sobrecarga** del método `mostrarDatos()` / `mostrarDatos(boolean)`. |
| `OrdenDeCompra` | Implementa `Registrable`. Compone un `Cliente` y una lista de `Producto`. |

### Paquete `interfaces`

| Interfaz | Descripción |
|---|---|
| `Registrable` | Contrato común: `registrar()` y `mostrarDatos()`. Implementada por `Cliente`, `Empleado`, `Proveedor`, `Producto` y `OrdenDeCompra`. |

### Paquete `exceptions`

| Clase | Descripción |
|---|---|
| `RutInvalidoException` | Excepción personalizada lanzada por `Rut` cuando el formato o el dígito verificador no son válidos. |

### Paquete `utils`

| Clase | Descripción |
|---|---|
| `LectorArchivos` | Lee `clientes.txt` y `productos.txt` y convierte cada línea en los objetos de dominio correspondientes. |

### Paquete `data`

| Clase | Descripción |
|---|---|
| `GestorTienda` | Administra las colecciones del sistema: `ArrayList<Cliente>`, `HashMap<String, Producto>` (catálogo) y `Stack<OrdenDeCompra>` (historial). Incluye búsqueda, filtrado, y el registro general polimórfico con `List<Registrable>` + `instanceof`. Incluye **sobrecarga** del método `registrarOrden()`. |

### Paquete `app`

| Clase | Descripción |
|---|---|
| `Main` | Punto de entrada. Ejecuta y demuestra cada requisito de la pauta en orden. |

---

## Estructura del proyecto

```
EFT_S9_GestionTienda/
├── recursos/
│   ├── clientes.txt
│   └── productos.txt
└── src/
    ├── model/
    │   ├── Rut.java
    │   ├── Direccion.java
    │   ├── Tarjeta.java
    │   ├── Persona.java
    │   ├── Cliente.java
    │   ├── Empleado.java
    │   ├── Proveedor.java
    │   ├── Producto.java
    │   └── OrdenDeCompra.java
    ├── interfaces/
    │   └── Registrable.java
    ├── exceptions/
    │   └── RutInvalidoException.java
    ├── utils/
    │   └── LectorArchivos.java
    ├── data/
    │   └── GestorTienda.java
    └── app/
        └── Main.java
```

---

## Instrucciones para clonar y ejecutar el proyecto

### En NetBeans

1. Clona el repositorio: `git clone <URL-del-repositorio>`
2. Abre NetBeans IDE → **File → Open Project** → selecciona la carpeta `EFT_S9_GestionTienda_NetBeans`.
3. Clic derecho sobre el proyecto → **Clean and Build**.
4. Clic derecho sobre el proyecto → **Run** (o `F6`).

> **Importante:** el programa lee los archivos `recursos/clientes.txt` y `recursos/productos.txt` con una ruta relativa a la raíz del proyecto. NetBeans ejecuta el proyecto usando la carpeta raíz como directorio de trabajo por defecto, así que no necesitas configurar nada adicional.

### En IntelliJ IDEA

1. Clona el repositorio: `git clone <URL-del-repositorio>`
2. Abre IntelliJ IDEA → **File → Open** → selecciona la carpeta `EFT_S9_GestionTienda`.
3. Marca la carpeta `src` como **Sources Root** (clic derecho sobre `src` → *Mark Directory as* → *Sources Root*), si IntelliJ no lo hace automáticamente.
4. Abre `app/Main.java` y ejecuta con el botón ▶ (Run).

> **Importante:** el programa lee los archivos `recursos/clientes.txt` y `recursos/productos.txt` usando una ruta relativa. Asegúrate de que el **directorio de trabajo (working directory)** de la configuración de ejecución sea la raíz del proyecto (`EFT_S9_GestionTienda/`), que es el valor por defecto en IntelliJ al ejecutar desde `Main.java`.

### Desde línea de comandos

```bash
# Ubicarse en la raíz del proyecto (donde está la carpeta recursos/)
cd EFT_S9_GestionTienda

# Compilar
javac -d out $(find src -name "*.java")

# Ejecutar
java -cp out app.Main
```

---

## Autor

- **Nombre:** Nicolás Vargas
- **Asignatura:** Desarrollo Orientado a Objetos I
- **Institución:** DuocUC Online
- **Actividad:** Evaluación Final Transversal (EFT) – Semana 9
