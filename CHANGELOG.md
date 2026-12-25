# Changelog

Todos los cambios notables de este proyecto se documentan en este archivo.

El formato sigue [Keep a Changelog](https://keepachangelog.com/es-ES/1.1.0/)
y el proyecto adopta [Versionado Semántico](https://semver.org/lang/es/).

## [1.1.0] - 2026-12-25

### INTERFACES
- Calendario: mostraba un mes con el nombre de otro y los días descolocados. Ahora también guarda los recordatorios de cada día, y el botón Atrás ya no queda tapado.
- Organizador de tareas: crear una tarea o arrastrarla fallaba siempre. Cada categoría tiene sus propias listas y Supr borra una tarea.
- Conversor de divisas: el botón de cada país elige su moneda, se añade el yuan, admite comas y avisa si la cantidad no es válida.
- Venta de entradas: los asientos salen en su sitio, los VIP no cambian cada vez que se abren y Cancel ya no cierra el programa.
- Piano, lector de XML y JavaHelp ya no dependen de rutas de un ordenador concreto.

### AccesoDatos
- MenuArchivos: la opción Salir daba error. Admite nombres con espacios y no falla si se escribe una letra.
- Servidor de películas: no compilaba y usaba el puerto de MongoDB. Atiende a varios clientes, y cada uno puede enviar varias películas.
- El cliente de películas comprueba los datos y ya no dice que ha enviado una película cuando no lo ha hecho.
- SQL2: el INSERT indica sus columnas.
- BuscaNumeros: el archivo se elige al ejecutarlo y ya no se salta parte de las líneas.

### Servicios_Procesos
- SSL: encuentra sus certificados.
- Cifrado: AES en modo GCM en lugar de ECB.
- UDP: los mensajes ya no llevan caracteres nulos y el cliente no espera para siempre.
- Sumadores: el segundo no se ejecutaba y el primero no contaba el último número.
- ClienteSMTP: vuelve a compilar y lee su configuración de variables de entorno.

### MongoDBapi
- Se puede ejecutar más de una vez.

### Proyecto
- Las librerías se buscan dentro del repositorio.
- El README explica qué necesita cada ejercicio y aclara las licencias de terceros.

## [1.0.0] - 2024-02-19

### Añadido
- Coleccion de proyectos Java desarrollados en Eclipse (acceso a datos, interfaces, servicios y procesos, informes y bases de datos).
- README que describe cada proyecto y las librerias incluidas.
- .gitignore de Eclipse para evitar subir la carpeta .metadata y artefactos de compilacion.
- Licencia MIT.

[1.1.0]: https://github.com/Mayky23/eclipse-workspace/releases/tag/v1.1.0
[1.0.0]: https://github.com/Mayky23/eclipse-workspace/releases/tag/v1.0.0
