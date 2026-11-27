/**
 * Modela una estacion meteorologica universitaria que almacena y procesa
 * las temperaturas diarias (en grados Celsius) de un periodo de monitoreo.
 *
 * @author [Tu Nombre Completo]
 * @version 1.0
 */
public class EstacionMeteorologica {

  // ATRIBUTOS 
  // POR HACER 
  private String nombreEstacion;
  private double[] temperaturas;
  private int numDias;

  // CONSTRUCTORES

  /**
   * Inicializa la estacion con el nombre predeterminado "Estacion UNAM"
   * y reserva espacio para una semana (7 dias), marcando cada posicion
   * inicialmente sin lectura registrada (-300.0).
   */
  public EstacionMeteorologica() {
    // POR HACER (1.1): Inicializa nombre, arreglo e inicializa todas las casillas con ciclo for.
    nombreEstacion = "Estacion UNAM";
    temperaturas = new double[7];

    for (int i = 0; i<7; i++){
      temperaturas[i] = -300.0;
    }

  }

  // POR HACER (Parte 5.3): Redacta la documentacion Javadoc para este constructor y los metodos restantes.
  public EstacionMeteorologica(String nombreEstacion, int numDias) {
    // POR HACER (1.2): Valida nombreEstacion y numDias; crea el arreglo e inicializa sus casillas en -300.0.
    this.nombreEstacion = (nombreEstacion != null) ? EstacionMeteorologica.nombreEstacion : "Estacion UNAM";
    this.numDias = (numDias > 0) ? EstacionMeteorologica.numDias : 7;
    
    for (int i = 0; i<numDias; i++) {
      temperaturas[i] = -300.0;
    }
  }

  // METODOS DE CONSULTA Y REGISTRO (PARTE 1)

  public String getNombreEstacion() {
    // POR HACER (1.3)
    return nombreEstacion;
  }

  public int getNumeroDias() {
    // POR HACER (1.3)
    return numDias;
  }

  /**
   * Registra la temperatura de un dia especifico en grados Celsius.
   * Solo modifica el arreglo si el indice es valido y la temperatura esta
   * dentro del rango fisico ambiental [-90.0, 60.0].
   *
   * @param indiceDia Posicion del dia a registrar (desde 0 hasta N - 1).
   * @param temp Temperatura ambiental registrada en grados Celsius.
   * @return true si el dato fue valido y se almaceno; false en caso contrario.
   */
  public boolean registrarTemperatura(int indiceDia, double temp) {
    // POR HACER (1.4): Valida indiceDia y el rango fisico de temp.
    if (indiceDia <= EstacionMeteorologica.getNumeroDias() && temp >= -90 && temp <= 60) {
      this.temperatura[indiceDia] = temp;
      return true;
    } else {
      return false;
    }
  }

  public double obtenerTemperatura(int indiceDia) {
    // POR HACER (1.5): Devuelve la lectura en indiceDia, o -300.0 si el indice es invalido.
    if (indiceDia <= EstacionMeteorologica.getNumeroDias()) {
      return temperatura[indiceDia];
    } else {
    return -300.0;
    }
  }

  // METODOS ESTADISTICOS (PARTE 2)

  public double calcularPromedio() {
    // POR HACER (2.1): Suma todas las temperaturas con un ciclo for y calcula el promedio.
    for (int i=0; i<EstacionMeteorologica.getNumeroDias(); i++) {
      double suma = suma + EstacionMeteorologica.obtenerTemperatura(i);
      if (i=(EstacionMeteorologica.getNumeroDias()-1)){
        double promedio = suma / EstacionMeteorologica.getNumeroDias();
      }
    }
    return promedio;
  }

  public double obtenerMaxima() {
    // POR HACER (2.2): Recorre el arreglo y encuentra el valor maximo.
    double temperaturaMaxima = EstacionMeteorologica.obtenerTemperatura(0);

    for (int i=1; i<EstacionMeteorologica.getNumeroDias(); i++){
      if (temperaturaMaxima<EstacionMeteorologica.obtenerTemperatura(i)) {
        temperaturaMaxima = EstacionMeteorologica.obtenerTemperatura(i);
      }
    }
    return temperaturaMaxima;
  }

  public int contarDiasCalurosos(double umbral) {
    // POR HACER (2.3): Cuenta cuantos dias superan estrictamente 'umbral'.
    int diasCalurosos = 0;

    for (int i=0; i<EstacionMeteorologica.getNumeroDias; i++){
      if (umbral<EstacionMeteorologica.obtenerTemperatura(i)){
        diasCalurosos++;
      };
    }
    return diasCalurosos;
  }

  @Override
  public String toString() {
    // POR HACER (2.4): Formato exacto:
    // "Estacion: <nombreEstacion> | Dias: <N> | Promedio: <prom> C | Maxima: <max> C"
    String resumen = "Estacion: %s | Dias: %i | Promedio: %.2f C | Maxima: %d C".formatted(
        EstacionMeteorologica.getNombreEstacion, EstacionMeteorologica.getNumeroDias,
        EstacionMeteorologica.calcularPromedio, EstacionMeteorologica.obtenerMaxima);
    return resumen;
  }

  // CONVERSION DE ESCALAS (PARTE 3)

  public double convertirAFahrenheit(double celsius) {
    // POR HACER (3.2): Decide si este metodo sera de instancia o static y realiza la conversion.
    return 0.0;
  }

  // POR HACER (3.3): Una vez creado Escala.java, descomenta y completa el metodo sobrecargado:
  /*
     public double calcularPromedio(Escala escala) {
     return 0.0;
     }
     */

  // RETOS (PARTE 4)

  public int buscarPrimerDiaHelada() {
    // POR HACER (4.1): Devuelve el indice del primer dia con temp <= 0.0, o -1 si no hubo heladas.
    return -1;
  }

  public double mayorCambioConsecutivo() {
    // POR HACER (4.2): Calcula la mayor variacion |t[i+1] - t[i]| entre dias seguidos.
    return 0.0;
  }
}
