# Práctica 7: Introducción a la Programación Orientada a Objetos
**Introducción a las Ciencias de la Computación (Semestre 2027-1)**  
**Facultad de Ciencias, UNAM**

---

## Datos del alumno
- **Nombre completo:** Nicolas Bustos Puente
- **Número de cuenta:** 427340976
- **Correo institucional:** [npuente01@ciencias.unam.mx]

---

## Descripción del proyecto
Este proyecto consta de un programa que almacena el nombre de una estación meteorológica, el número de días
a los que se le harán las mediciones de temperatura, y las mismas mediciones; pudiendo generar reportes, calcular
promedios de las temperaturas registradas y convertir grados celsius a fahrenheit.

## Comandos para compilar, ejecutar y documentar


### 1. Compilación
javac -d bin src/*.java


### 2. Ejecución
java -cp bin PruebaEstacionMeteorologica


### 3. Generación de documentación Javadoc
# Escribe aquí el comando para generar la documentación en la carpeta doc/
javadoc -d doc -author -version src/*.java

### 4. Salida de consola de las pruebas:

================================================================================
  ICC 2027-1 | VERIFICACION AUTOMATIZADA: ESTACION METEOROLOGICA (MINI-LAB 10)
================================================================================

>>> 1. PROBANDO CONSTRUCTORES, INICIALIZACION Y ACCESO SEGURO:
  [OK] Constructor por omision asigna "Estacion UNAM" y 7 dias
  [OK] Constructor por omision inicializa las casillas en -300.0 (sin lectura)
  [OK] Constructor con parametros valida nombre null y numDias <= 0 (usa 7)
  [OK] registrarTemperatura guarda valor valido en [0] y mantiene sin captura [5] en -300.0
  [OK] registrarTemperatura rechaza indices fuera de rango (-1 y 10)
  [OK] registrarTemperatura rechaza lecturas fuera de [-90.0, 60.0]
  [OK] obtenerTemperatura devuelve -300.0 en indices fuera de rango (-1 y 10)

>>> 2. PROBANDO ESTADISTICAS BASICAS Y toString():
  [OK] obtenerTemperatura(3) coincide con el ejemplo de la tabla (23.0)
  [OK] calcularPromedio de {18.5, 21.0, 19.5, 23.0, 17.0} es 19.8
  [OK] obtenerMaxima de {18.5, 21.0, 19.5, 23.0, 17.0} es 23.0
  [OK] obtenerMaxima funciona cuando TODAS las lecturas son negativas (-3.2)
  [OK] contarDiasCalurosos(> 20.0) en CU-UNAM devuelve 2
  [OK] contarDiasCalurosos(> 30.0) devuelve 0 cuando ninguno supera el umbral
  [OK] toString() devuelve el resumen estadistico exacto

>>> 3. PROBANDO CONVERSION A FAHRENHEIT Y ESCALAS:
  [OK] convertirAFahrenheit(0.0) devuelve 32.0 y convertirAFahrenheit(20.0) devuelve 68.0
  [OK] calcularPromedio(Escala.CELSIUS) devuelve 19.8
  [OK] calcularPromedio(Escala.FAHRENHEIT) devuelve 67.64

>>> 4. PROBANDO RETOS (HELADA Y VARIACION CONSECUTIVA):
  [OK] buscarPrimerDiaHelada en {12.0, 4.5, 0.0, -2.5, 3.0} devuelve indice 2
  [OK] buscarPrimerDiaHelada devuelve -1 si no hubo temperaturas <= 0.0
  [OK] mayorCambioConsecutivo en {18.0, 20.0, 11.5, 15.0, 22.0} es 8.5
  [OK] mayorCambioConsecutivo detecta el mayor cambio en el ultimo par (13.0)
  [OK] mayorCambioConsecutivo con 1 solo dia devuelve 0.0 sin excepcion

================================================================================
  RESUMEN DE PRUEBAS: 22 / 22 pruebas superadas con exito.
================================================================================

>>> 5. PRUEBA PERSONALIZADA:
Estacion: Bustos | Dias: 5 | Promedio: -58.4 C | Maxima: 13.0 C
Promedio en Celsius: -58.44 C
Promedio en Fahrenheit: -73.192 F

### 5. Comentarios adicionales:
Mi parte favorita de la práctica fue poder pensar por mi cuenta cómo resolver los
problemas de los ciclos for para obtener el resultado que necesitamos, como el de
encontrar el mayor cambio consecutivo. Personalmente la parte que menos disfruto es
documentar el código y realizar los reportes, aunque entiendo que es parte fundamental
del proceso de desarrollo.
Aún tengo que consultar proyectos pasados o investigar en internet para recordar la
sintaxis de algunas cosas, pero espero que pronto y con la práctica deje de ser necesario.
