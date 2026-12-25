# Eclipse Workspace

![License](https://img.shields.io/badge/license-MIT-green)
![Java](https://img.shields.io/badge/Java-007396?logo=openjdk&logoColor=white)
![Eclipse](https://img.shields.io/badge/Eclipse-IDE-2C2255?logo=eclipseide&logoColor=white)
![Version](https://img.shields.io/badge/version-1.0.0-blue)

Espacio de trabajo de **Eclipse** con una colección de **proyectos Java** desarrollados durante la formación (acceso a datos, interfaces gráficas, servicios y procesos, informes y bases de datos).

## Contenido

Cada carpeta es un proyecto Java independiente:

| Proyecto | Tema |
| --- | --- |
| `AccesoDatos` | Acceso a datos |
| `INTERFACES`, `INTERFACES_MEDAC` | Interfaces gráficas (Swing) |
| `Servicios_Procesos` | Servicios y procesos |
| `Jasper` | Informes con JasperReports |
| `JavaHelp` | Ayuda integrada (JavaHelp) |
| `MongoDB`, `MongoDBapi` | Bases de datos con MongoDB |
| `MedacProyects` | Proyectos varios |

En la raíz también se incluyen las librerías (`.jar`) que usan algunos proyectos: JFugue, JGoodies Forms, MigLayout y el conector MySQL.

## Uso

Abre la carpeta como *workspace* en **Eclipse** (`File > Switch Workspace`) o importa un proyecto concreto con `File > Import > Existing Projects into Workspace`.

> [!NOTE]
> La carpeta `.metadata/` contiene la configuración interna del workspace de Eclipse y no forma parte del código. El `.gitignore` incluido evita que se vuelva a subir en futuros commits.

---

## Licencia

Distribuido bajo licencia [MIT](LICENSE). © 2026 Miguel Ángel Roldán de Haro ([Mayky23](https://github.com/Mayky23)).
