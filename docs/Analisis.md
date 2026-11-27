# Analisis del Problema - Sistema AulaLogic

## 1. Descripcion General
El sistema AulaLogic automatiza el control de calificaciones de un curso universitario, permitiendo almacenar tres notas parciales por estudiante, calcular indicadores individuales y grupales, y conservar la informacion entre sesiones mediante un archivo de texto delimitado por punto y coma.

## 2. Analisis Entrada - Proceso - Salida (EPS)

### Entradas
- **Datos del estudiante:** Codigo (`String`), Nombre completo (`String`).
- **Calificaciones:** Tres notas enteras (`int[]` de tamano 3) en el rango `[0, 20]`.
- **Opciones de usuario:** Seleccion del menu (`1` a `6`) y codigo de busqueda.
- **Archivo de entrada:** Lineas de `datos/estudiantes.txt` con formato `codigo; nombre; n1;n2;n3`.

### Procesos
- **Validacion:** Verificacion de unicidad de codigo en el `ArrayList`, ausencia de caracteres `;` o cadenas vacias, y validacion de rango `[0, 20]`.
- **Calculos individuales:**
  - `Promedio = (n1 + n2 + n3) / 3.0`
  - `Maxima = max(n1, n2, n3)` y `Minima = min(n1, n2, n3)`
  - `Estado = (Promedio >= LIMITE_APROBACION) ? "APROBADO" : "REPROBADO"`
- **Indicadores grupales:** Conteo de aprobados/reprobados, promedio general del curso, porcentaje de aprobacion, identificacion de extremos, filtrado bajo el promedio general y ordenamiento burbuja descendente por promedio.
- **Persistencia:** Serializacion y deserializacion de objetos `Estudiante` hacia y desde `datos/estudiantes.txt`.

### Salidas
- Mensajes de confirmacion y alertas de validacion en consola.
- Ficha detallada de estudiante en busqueda y listado general.
- Reporte academico completo con estadisticas del curso.
- Archivo `datos/estudiantes.txt` actualizado sin duplicados.
