# Clínica Veterinaria "Patitas Felices" – Proyecto Final POO 2026-2

Sistema en Java con interfaz Swing (JFrame). Todos los datos se guardan en memoria, en **arreglos de objetos**: no usa base de datos ni librerías externas.

## Cómo ejecutarlo

**Opción 1 (doble clic):** `ejecutar.bat`. Compila y abre el programa. Requiere JDK 17 o superior.

**Opción 2 (NetBeans, recomendada):** la carpeta `PatitasFelices` ya es un proyecto de NetBeans. Usen *File → Open Project…*, elijan `PatitasFelices` y luego *Run → Run Project* (F6). Requiere JDK 21, igual que los ejercicios del curso. Cada ventana `Frm*.java` tiene su `Frm*.form`, así que se abre en la pestaña **Design** del diseñador de NetBeans, igual que en los ejercicios del curso. Para modificar una ventana, háganlo desde el diseñador; no editen a mano el bloque `initComponents()` (código generado).

**Opción 3 (consola):**
```
javac -encoding UTF-8 -d build src/*.java
java -cp build Principal
```

## Usuarios de prueba

| Rol | Usuario | Contraseña | Ve en el menú |
|---|---|---|---|
| Administrador | `admin` | `admin123` | Empleados, Servicios, Medicamentos, Reportes, Comprobantes |
| Recepcionista | `recep` | `recep123` | Clientes, Mascotas, Citas, Comprobantes |
| Veterinario | `vet` (Ana) / `vet2` (Luis) | `vet123` | Atenciones |

La "fecha de trabajo" del login es la fecha que el sistema toma como **hoy**: por defecto, 01/12/2026. Ya vienen cargados 3 clientes, 4 mascotas (perro, gato y ave), 6 servicios y 4 medicamentos (uno vencido, para probar esa validación). También hay 7 atenciones de noviembre (María ya es **Cliente Frecuente**) y 3 citas programadas para hoy.

## División del trabajo

Todas las clases están juntas directamente en la carpeta `src` (sin paquetes). La división por integrante es por clases:

### 🟦 Parte 1 – Mathias Felix Levano Guillen (Administración, seguridad y reportes)
RF01, RF04, RF10, RF11 y RF12
- **Modelo:** `Persona` (abstracta), `Empleado` (abstracta), `Administrador`, `Recepcionista`, `Veterinario`, `Servicio`, `GestionEmpleados`, `GestionServicios`, `Clinica`, `Fecha`, `Hora`, `Utilitario`
- **Interfaz `Reporte`:** `ReporteServicios`, `ReporteIngresos`, `ReporteVeterinarios`, `ReporteClientesFrecuentes`
- **Ventanas:** `FrmLogin`, `FrmMenuPrincipal`, `FrmEmpleados`, `FrmServicios`, `FrmReportes`
- **Arranque:** `Principal`

### 🟩 Parte 2 – Adrian Yang Yu Yu Guzman (Recepción: clientes, mascotas y citas)
RF02, RF03, RF05 y RF09
- **Modelo:** `Cliente`, interfaz `CategoriaCliente` (`CategoriaRegular`, `CategoriaFrecuente`), `Mascota` (abstracta), `Perro`, `Gato`, `Ave`, `Cita`, `GestionClientes`, `GestionMascotas`, `GestionCitas`
- **Ventanas:** `FrmClientes`, `FrmMascotas`, `FrmCitas`

### 🟧 Parte 3 – Joaquin Samuel Fabrizio Guerrero Ramos (Atención, inventario y facturación)
RF06, RF07 y RF08
- **Modelo:** `AtencionVeterinaria`, `CambioEstado`, `DetalleMedicamento`, `Medicamento`, `Comprobante` (abstracta), `Boleta`, `Factura`, `DetalleComprobante`, `GestionAtenciones`, `GestionMedicamentos`, `GestionComprobantes`
- **Ventanas:** `FrmAtenciones`, `FrmMedicamentos`, `FrmComprobantes`
- **También le corresponde:** el método `Clinica.finalizarAtencion(...)`

## Dónde está cada concepto de POO

| Concepto | Ejemplo en el código |
|---|---|
| Arreglos de objetos | Todas las clases `Gestion*` (`Empleado[] empleados` + `numEmp`, etc.). Las búsquedas devuelven la posición en el arreglo o `-1`, como `buscarProducto` en los ejercicios. `GestionEmpleados` guarda además un arreglo aparte `Veterinario[]` para las citas. |
| Herencia | `Persona → Empleado → Veterinario`, `Mascota → Perro`, `Comprobante → Factura` |
| Clases abstractas | `Persona`, `Empleado`, `Mascota`, `Comprobante` |
| Polimorfismo | `calcularDosis()` y `getCaracteristica()` (Perro/Gato/Ave), `getPermisos()` (roles), `calcularDescuento()` (categorías), `llenarTabla()` (reportes), `getDatosCliente()` y `getNombreCliente()` (Boleta/Factura). El código no usa `instanceof` ni `null`: los datos propios de cada subclase se obtienen con métodos sobrescritos. |
| Interfaces | `Reporte`, `CategoriaCliente` |
| Sobrecarga | Constructores de `Servicio`, `Fecha` y `Hora` (desde texto `dd/mm/aaaa` y `hh:mm`), y `registrarHistorial` en `Clinica` |
| Encapsulamiento | Atributos `private`/`protected` con getters y setters |
| Gestión de estados | `AtencionVeterinaria` (Programada → En Atención → Finalizada/Cancelada, con historial) y `Cita` |
| GUI con JFrame | 11 formularios `.form` de NetBeans (`Frm*`, clases que heredan de `JFrame`): `JMenuBar`, `JTable` + `DefaultTableModel`, `JComboBox`, `JRadioButton`, `JOptionPane`. Los eventos usan `new ActionListener(){...}`, como en los ejercicios. |

## Prueba rápida del flujo completo
1. Entren como **recep**, vayan a *Citas* y programen una cita. Prueben también un horario cruzado: verán la causa del rechazo.
2. Entren como **vet**, vayan a *Atenciones*, elijan la cita y pulsen *Iniciar atención*. Escriban el diagnóstico y agreguen medicamentos; prueben con "Ivermectina", que está vencida. Luego *Finalizar y facturar*.
3. Entren como **admin** y abran *Reportes gerenciales*.
