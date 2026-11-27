# Matriz de Casos de Prueba - AulaLogic

| Caso | Situacion a comprobar | Datos de entrada | Resultado esperado | Resultado obtenido | Estado |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **CP01** | Registro correcto de un estudiante | Codigo: `E001`, Nombre: `Ana Torres`, Notas: `15, 18, 12` | Se registra en memoria y muestra mensaje de exito. | Estudiante registrado exitosamente. | APROBADO |
| **CP02** | Intento de registrar codigo duplicado | Codigo: `E001` (ya existente) | El sistema rechaza el codigo y solicita uno nuevo sin cerrar el programa. | Muestra error de codigo duplicado y vuelve a pedirlo. | APROBADO |
| **CP03** | Calificacion fuera de rango permitido | Nota 1: `25`, luego `-3`, luego `16` | Rechaza `25` y `-3` indicando rango `0-20`, acepta `16`. | Valida correctamente y solicita nuevamente hasta ingresar `16`. | APROBADO |
| **CP04** | Promedio igual al limite de aprobacion | Variante D (Limite 14). Codigo: `E002`, Notas: `14, 14, 14` | Promedio `14.00`, Estado: `APROBADO`. | Promedio `14.00` y estado `APROBADO`. | APROBADO |
| **CP05** | Busqueda de un estudiante existente | Opcion `3`, Codigo: `E001` | Muestra codigo, nombre, notas, promedio (`15.00`), max (`18`), min (`12`) y estado. | Presenta todos los datos completos del estudiante. | APROBADO |
| **CP06** | Busqueda de un estudiante inexistente | Opcion `3`, Codigo: `E999` | Muestra mensaje informativo indicando que no existe. | Muestra mensaje de estudiante no encontrado. | APROBADO |
| **CP07** | Reporte sin estudiantes registrados | Opcion `4` con lista vacia | Muestra aviso de lista vacia sin error de division por cero. | Muestra mensaje informativo sin excepciones. | APROBADO |
| **CP08** | Guardado y recuperacion al reiniciar | Opcion `6` (Salir) y volver a ejecutar el programa | Guarda en `datos/estudiantes.txt` y al reiniciar carga los registros automaticamente. | Carga los registros previos y recalcula promedios y estados. | APROBADO |
