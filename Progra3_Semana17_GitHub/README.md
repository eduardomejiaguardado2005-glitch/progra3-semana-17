# Programación III — Semana 17

Sergio Eduardo Mejía Guardado — MG-69752-25

Proyecto de concurrencia Java: Thread, Runnable, Swing y HttpServer.

## Ejecución
Abrir `src` como carpeta de fuentes en IntelliJ IDEA con JDK 17 o 21. Ejecutar `semana17.web.ServidorCooperativa` y visitar:

- http://localhost:8080/socios (200)
- http://localhost:8080/socio?id=9 (404)
- http://localhost:8080/socio?id=abc (400)

Ejecutar `semana17.swing.VentanaFluida` y pulsar Generar reporte. Para probar `/total`, detener el servidor anterior y ejecutar `semana17.ejercicios.ServidorTotal`.

## Pruebas
La carpeta `pruebas` contiene resultados HTTP en texto y capturas Swing. Faltan las tres capturas del navegador solicitadas por la guía; deben obtenerse al abrir las rutas anteriores.
