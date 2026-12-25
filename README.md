# Eclipse Workspace

![License](https://img.shields.io/badge/license-MIT-green)
![Java](https://img.shields.io/badge/Java-007396?logo=openjdk&logoColor=white)
![Eclipse](https://img.shields.io/badge/Eclipse-IDE-2C2255?logo=eclipseide&logoColor=white)
![Version](https://img.shields.io/badge/version-1.1-blue)

Espacio de trabajo de **Eclipse** con una colección de **proyectos Java** desarrollados durante la formación (acceso a datos, interfaces gráficas, servicios y procesos, informes y bases de datos).

## Contenido

Cada carpeta es un proyecto Java independiente:

| Proyecto | Tema |
| --- | --- |
| `AccesoDatos` | Ficheros, XML, MySQL, sockets y un servidor de películas con MongoDB |
| `INTERFACES`, `INTERFACES_MEDAC` | Interfaces gráficas con Swing: calendario, organizador de tareas, conversor de divisas, piano… |
| `Servicios_Procesos` | Hilos, procesos, TCP, UDP, SSL, cifrado y correo |
| `Jasper` | Informes con JasperReports |
| `JavaHelp` | Ayuda integrada (JavaHelp) |
| `MongoDB`, `MongoDBapi` | Bases de datos con MongoDB |
| `MedacProyects` | Proyectos varios |

En la raíz también se incluyen las librerías (`.jar`) que usan algunos proyectos: JFugue, JGoodies Forms, MigLayout y el conector MySQL.

## Uso

Abre la carpeta como *workspace* en **Eclipse** (`File > Switch Workspace`) o importa un proyecto concreto con `File > Import > Existing Projects into Workspace`.

Algunos ejercicios necesitan algo más:

| Ejercicio | Qué necesita |
| --- | --- |
| `AccesoDatos/src/SQL` | MySQL en marcha en el equipo |
| `AccesoDatos/src/ServerPeliculas`, `MongoDBapi` | MongoDB en marcha y su driver, [`mongo-java-driver` 3.12](https://mvnrepository.com/artifact/org.mongodb/mongo-java-driver/3.12.14). `MongoDBapi` lo descarga solo con Maven. |
| `JavaHelp` | La librería [`javahelp` 2.0.05](https://mvnrepository.com/artifact/javax.help/javahelp/2.0.05) |
| `Servicios_Procesos/src/Tema11/ClienteSMTP.java` | Las variables de entorno `CORREO_USUARIO` y `CORREO_CLAVE` |

> [!NOTE]
> La carpeta `.metadata/` contiene la configuración interna del workspace de Eclipse y no forma parte del código. El `.gitignore` incluido evita que se vuelva a subir en futuros commits.

---

## Licencia

Mi código se distribuye bajo licencia [MIT](LICENSE). Las librerías incluidas (JFugue, JGoodies Forms, MigLayout, MySQL Connector/J, JavaMail, Commons Net y JavaHelp) son de sus autores y conservan sus propias licencias.

© 2026 Miguel Ángel Roldán de Haro ([Mayky23](https://github.com/Mayky23)).
