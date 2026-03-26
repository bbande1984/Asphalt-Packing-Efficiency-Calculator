# Asphalt Packing Efficiency Calculator

> **Calculadora de Eficiencia de Empaquetamiento de Partículas para Agregados Asfálticos**  
> Implementación del modelo matemático de Sudduth (2025)

---

## 📋 Descripción

Aplicación de escritorio desarrollada en **Java con Swing** que permite calcular la eficiencia de empaquetamiento de partículas en mezclas de agregados asfálticos. El software implementa el conjunto completo de ecuaciones presentadas en **Sudduth (2025)**, permitiendo analizar distribuciones granulométricas, determinar gradaciones óptimas y visualizar los resultados mediante gráficos interactivos.

La herramienta está orientada a ingenieros civiles, investigadores y profesionales del área de pavimentación que necesiten evaluar y optimizar la composición granulométrica de mezclas asfálticas en caliente (Hot Mix Asphalt).

---

## ✨ Características Principales

- Cálculo de eficiencia de empaquetamiento mediante la Ecuación 18 de Sudduth
- Determinación de diámetros medios D₁ (promedio numérico) y D₅ (momento de orden 5)
- Cálculo de fracciones de empaquetamiento φₙ y φₙᵤₗₜ para sistemas multicomponente
- Generación de gradaciones óptimas con razón Z constante (Furnas, McGeary, √2)
- Distribución óptima de partículas según Ecuación 9: fᵢ = √Dᵢ / Σ√Dᵢ
- Interfaz gráfica de tres pestañas: entrada de datos, resultados y gráficos
- Tabla editable de diámetros y masas de partículas
- Soporte para Loose y Dense Random Packing (φₘ = 0.589 y 0.639)
- Visualización con JFreeChart: curvas granulométricas y distribuciones comparativas
- Exportación de resultados a Excel mediante Apache POI 5.2.5

---

## 🧮 Ecuaciones Implementadas

| Ecuación | Descripción | Fórmula |
|----------|-------------|---------|
| Ec. 7 | Diámetro promedio numérico | D₁ = Σ(fᵢ · Dᵢ) |
| Ec. 6 | Diámetro de momento 5 | D₅ = Σ(fᵢ · Dᵢ⁵) / Σ(fᵢ · Dᵢ⁴) |
| Ec. 18 | Eficiencia de empaquetamiento | E = 100 × [(D₅/D₁ − 1) / R] |
| Ec. 13 | Fracción de empaquetamiento última | φₙᵤₗₜ = 1 − (1 − φₘ)ⁿ |
| Ec. 5 | Fracción máxima de empaquetamiento | φₙ = φₙᵤₗₜ − (φₙᵤₗₜ − φₘ) · α · e^(1−D₅/D₁) |
| Ec. 9 | Distribución óptima de partículas | fᵢ = √Dᵢ / Σ√Dᵢ |
| Ec. D-10 | Razón Z óptima | Z = (1/(1 − φₘ))² |

> **Constante α = 0.268** (Sudduth, 2025)

---

## 🗂️ Estructura del Proyecto

```
AsphaltPackingEfficiencyCalculator/
├── src/
│   └── com/asphalt/packing/
│       ├── Main.java                        # Punto de entrada de la aplicación
│       ├── calculator/
│       │   └── PackingCalculator.java       # Motor de cálculos (todas las ecuaciones)
│       ├── model/
│       │   ├── Particle.java               # Entidad: fracción de tamiz / partícula
│       │   └── CalculationResults.java     # Contenedor de resultados
│       ├── ui/
│       │   ├── MainFrame.java              # Ventana principal (JFrame)
│       │   ├── InputPanel.java             # Pestaña: entrada de datos
│       │   ├── ResultsPanel.java           # Pestaña: resultados calculados
│       │   └── GraphPanel.java             # Pestaña: gráficos JFreeChart
│       └── util/
│           └── Constants.java             # Constantes físicas y de cálculo
├── lib/
│   ├── jfreechart-1.5.4.jar               # Librería de gráficos
│   ├── jcommon-1.0.24.jar                 # Dependencia de JFreeChart
│   ├── poi-5.2.5.jar                      # Apache POI — núcleo Excel
│   ├── poi-ooxml-5.2.5.jar               # Apache POI — soporte .xlsx (OOXML)
│   ├── poi-ooxml-schemas-4.1.2.jar       # Esquemas XML para POI
│   ├── xmlbeans-5.1.1.jar                # Procesamiento XML (dependencia POI)
│   ├── commons-compress-1.24.0.jar       # Compresión (dependencia POI)
│   └── commons-collections4-4.4.jar      # Colecciones (dependencia POI)
├── nbproject/                              # Configuración de NetBeans
├── build.xml                               # Script de compilación Ant
└── manifest.mf
```

---

## ⚙️ Requisitos

| Componente | Versión |
|------------|---------|
| Java JDK | 8 o superior |
| JFreeChart | 1.5.4 (incluido en `/lib`) |
| JCommon | 1.0.24 (incluido en `/lib`) |
| Apache POI | 5.2.5 (incluido en `/lib`) |
| IDE recomendado | NetBeans 12+ / IntelliJ IDEA / Eclipse |

Todas las dependencias están incluidas en la carpeta `/lib`. No se requiere gestor de dependencias externo (Maven/Gradle).

---

## 🚀 Instalación y Ejecución

### Opción 1 — Usando NetBeans

1. Clone el repositorio:
   ```bash
   git clone https://github.com/AlejandroPicon/AsphaltPackingEfficiencyCalculator.git
   ```
2. Abra NetBeans IDE y seleccione **File → Open Project**.
3. Navegue hasta la carpeta del proyecto y ábrala.
4. Ejecute con **Run Project** (F6) o directamente desde `Main.java`.

### Opción 2 — Usando Apache Ant (línea de comandos)

```bash
# Compilar
ant compile

# Crear JAR ejecutable
ant jar

# Ejecutar
ant run
```

### Opción 3 — Compilación manual con javac

```bash
# En Linux / macOS
javac -cp "lib/*" -d build/classes src/com/asphalt/packing/**/*.java
java  -cp "build/classes:lib/*" com.asphalt.packing.Main

# En Windows
javac -cp "lib\*" -d build\classes src\com\asphalt\packing\**\*.java
java  -cp "build\classes;lib\*" com.asphalt.packing.Main
```

---

## 🖥️ Uso de la Aplicación

### Pestaña 1 — Entrada de Datos
Ingrese los diámetros de partícula (mm) y sus masas correspondientes (g) en la tabla editable. Seleccione el tipo de empaquetamiento: **Loose** (φₘ = 0.589) o **Dense** (φₘ = 0.639). Opcionalmente, genere una gradación automática seleccionando una razón Z constante (Z = 2.0, √2, 4.0 o 7.0 McGeary).

### Pestaña 2 — Resultados
Visualice los valores calculados: D₁, D₅, D₅/D₁, R (Dmax/Dmin), φₙ, φₙᵤₗₜ y la **eficiencia de empaquetamiento (%)**. Consulte la tabla de distribución óptima de fracciones volumétricas para cada fracción granulométrica.

### Pestaña 3 — Gráficos
Observe la curva granulométrica acumulada de la distribución actual frente a la distribución óptima calculada por el modelo de Sudduth. Los gráficos se actualizan automáticamente al recalcular.

### Botones principales

| Botón | Función |
|-------|---------|
| 🔄 Recalcular | Ejecuta todos los cálculos con los datos actuales |
| 📄 Exportar Excel | Exporta resultados a formato `.xlsx` mediante Apache POI |
| ❓ Ayuda | Muestra un resumen de las ecuaciones y el flujo de uso |

---

## 📐 Constantes de Referencia

```java
PHI_M_LOOSE  = 0.589    // Loose Random Packing
PHI_M_DENSE  = 0.639    // Dense Random Packing
ALPHA        = 0.268    // Factor de distribución (Sudduth, 2025)
Z_FURNAS     = 2.0      // Razón Z recomendada (Furnas)
Z_SQRT2      = 1.414    // √2
Z_MCGEARY    = 7.0      // McGeary experimental óptimo
D_MIN        = 0.075 mm // Tamiz No. 200
D_MAX        = 25.0 mm  // 1 pulgada
```

---

## 📚 Referencia Bibliográfica

> Sudduth, R. D. (2025). *A New Analysis of the Packing Efficiency of Particle Distributions*.

---

## 🛣️ Roadmap

- [x] Cálculo completo de eficiencia de empaquetamiento (Sudduth, 2025)
- [x] Generación de gradaciones con Z constante
- [x] Visualización de curvas granulométricas con JFreeChart
- [x] Integración de Apache POI para exportación Excel
- [ ] Exportación de gráficos a imagen (PNG / PDF)
- [ ] Importación de datos desde archivo CSV
- [ ] Comparación simultánea de múltiples distribuciones

---

## 👤 Autor

**Alejandro Picon Carvajal**  
Universidad EAN

---

*Desarrollado como herramienta de apoyo a la investigación en ingeniería de pavimentos.*
