/**
 * Modela una estacion meteorologica universitaria que almacena y procesa
 * las temperaturas diarias (en grados Celsius) de un periodo de monitoreo.
 *
 * @author Nicolas Bustos Puente / 427340976
 * @version 2.0
 */
public class EstacionMeteorologica {

    // ATRIBUTOS 
    // POR HACER 
    private String nombreEstacion;
    private double[] temperatura;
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
        temperatura = new double[7];
        numDias = 7;

        for (int i = 0; i<7; i++){
            temperatura[i] = -300.0;
        }

    }

    // POR HACER (Parte 5.3): Redacta la documentacion Javadoc para este constructor y los metodos restantes.
    /**
     *Inicializa la estacion con el nombre y numero de dias especificado.
     *
     * @param nombreEstacion nombre de la estacion meteorologica
     * @param numDias numero de dias que se registraran 
     */
    public EstacionMeteorologica(String nombreEstacion, int numDias) {
        // POR HACER (1.2): Valida nombreEstacion y numDias; crea el arreglo e inicializa sus casillas en -300.0.
        this.nombreEstacion = (nombreEstacion != null) ? nombreEstacion : "Estacion UNAM";
        this.numDias = (numDias > 0) ? numDias : 7;

        temperatura = new double[this.numDias];

        for (int i = 0; i<numDias; i++) {
            temperatura[i] = -300.0;
        }
    }

    // METODOS DE CONSULTA Y REGISTRO (PARTE 1)
    /**
     * getter para el nombre de la estacion
     *
     * @return el nombre de la estacion registrada
     */
    public String getNombreEstacion() {
        // POR HACER (1.3)
        return nombreEstacion;
    }

    /**
     * getter para el numero de dias que se registraran
     *
     * @return el numero de dias a registrar
     */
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
        if (indiceDia >= 0 && indiceDia < getNumeroDias() && temp >= -90 && temp <= 60) {
            this.temperatura[indiceDia] = temp;
            return true;
        } else {
            return false;
        }
    }

    /**
     * Devuelve la temperatura registrada en el indice de dia especificado
     *
     * @param indiceDia El indice del dia del que se quiere consultar la temperatura registrada
     * @return la temperatura del dia especificado
     */
    public double obtenerTemperatura(int indiceDia) {
        // POR HACER (1.5): Devuelve la lectura en indiceDia, o -300.0 si el indice es invalido.
        if (indiceDia >= 0 && indiceDia < getNumeroDias()) {
            return temperatura[indiceDia];
        } else {
            return -300.0;
        }
    }

    // METODOS ESTADISTICOS (PARTE 2)
    /**
     * Calcula el promedio de las temperaturas registradas
     *
     * @return el promedio de las temperaturas registradas
     */
    public double calcularPromedio() {
        // POR HACER (2.1): Suma todas las temperaturas con un ciclo for y calcula el promedio.
        double suma = 0.0;
        for (int i=0; i < getNumeroDias(); i++) { // se recorre cada temperatura registrada
            suma = suma + obtenerTemperatura(i); // se suma la nueva temperatura al acumulado de las anteriores
        }
        return suma / getNumeroDias(); // se divide el acumulado entre los dias para obtener el promedio
    }

    /**
     * obtiene la mayor temperatura registrada
     *
     * @return la mayor temperatura registrada
     */
    public double obtenerMaxima() {
        // POR HACER (2.2): Recorre el arreglo y encuentra el valor maximo.
        double temperaturaMaxima = obtenerTemperatura(0); // La temperatura maxima inicia siendo la primera registrada

        for (int i=1; i < getNumeroDias(); i++){
            if (temperaturaMaxima<obtenerTemperatura(i)) { // cuando se detecta una temperatura mayor a la maxima anterior,
                temperaturaMaxima = obtenerTemperatura(i); // se guarda esa como temperaturaMaxima
            }
        }
        return temperaturaMaxima;
    }

    /**
     * Cuenta el numero de dias mayores a un umbral especificado
     *
     * @param umbral el limite que se requiere cruzar para contar al dia como dia caluroso
     * @return el numero de dias que cruzan el umbral de temperatura especificado
     */
    public int contarDiasCalurosos(double umbral) {
        // POR HACER (2.3): Cuenta cuantos dias superan estrictamente 'umbral'.
        int diasCalurosos = 0;

        for (int i=0; i < getNumeroDias(); i++){
            if (umbral<obtenerTemperatura(i)){
                diasCalurosos++;
            }
        }
        return diasCalurosos;
    }

    /**
     * Imprime un resumen de los datos registrados en la estacion:
     * nombre, numero de dias registrados, promedio de temperatura y temperatura maxima.
     *
     * @return el nombre, numero de dias registrados, promedio de temperatura y temperatura maxima de la estacion.
     */
    @Override
    public String toString() {
        // POR HACER (2.4): Formato exacto:
        // "Estacion: <nombreEstacion> | Dias: <N> | Promedio: <prom> C | Maxima: <max> C"
        String resumen = "Estacion: %s | Dias: %d | Promedio: %.1f C | Maxima: %.1f C".formatted(
                getNombreEstacion(), getNumeroDias(),
                calcularPromedio(), obtenerMaxima()
                );
        return resumen;
    }

    // CONVERSION DE ESCALAS (PARTE 3)
    /**
     * convierte la temperatura en grados celsius a grados fahrenheit
     *
     * @param celsius los grados celsius que se quieren transformar a grados fahrenheit
     * @return la temperatura expresada en grados fahrenheit
     */
    public static double convertirAFahrenheit(double celsius) {
        // POR HACER (3.2): Decide si este metodo sera de instancia o static y realiza la conversion.
        return ((celsius * 1.8) + 32.0);
    }

    // POR HACER (3.3): Una vez creado Escala.java, descomenta y completa el metodo sobrecargado:
    /**
     * Calcula el promedio de temperaturas registradas en la escala especificada (celsius o fahrenheit)
     *
     * @param escala la escala en la que se requiere el promedio (celsius o fahrenheit)
     * @return el promedio de temperaturas registradas
     */
    public double calcularPromedio(Escala escala) {
        if (escala == Escala.FAHRENHEIT) { //se usa el tipo enumerado especifico
            return convertirAFahrenheit(calcularPromedio());
        }

        return calcularPromedio();
    }


    // RETOS (PARTE 4)
    /**
     * Busca el indice del primer dia con temperatura menor o igual a 0.0 celsius
     *
     * @return el indice del primer dia con temperatura menor o igual a 0.0 celsius
     */
    public int buscarPrimerDiaHelada() {
        // POR HACER (4.1): Devuelve el indice del primer dia con temp <= 0.0, o -1 si no hubo heladas.
        for (int i=0; i < getNumeroDias(); i++){
            if (obtenerTemperatura(i) <=0.0){
                return i; //en cuanto encuentra el primer dia de helada, regresa el indice y termina.
            }
        }
        return -1;
    }

    /**
     * Calcula la mayor variacion de temperatura entre dos dias consecutivos cualesquiera dentro de las
     * temperaturas registradas en la estacion.
     *
     * @return la mayor variacion de temperatura entre dos dias
     */
    public double mayorCambioConsecutivo() {
        // POR HACER (4.2): Calcula la mayor variacion |t[i+1] - t[i]| entre dias seguidos.
        double mayorCambio = 0.0;

        if (getNumeroDias() < 2){
            return 0.0;
        } else {
            mayorCambio = Math.abs(obtenerTemperatura(0) //obtenemos la diferencia entre las dos primeras temperaturas
                    - obtenerTemperatura(1));            // y la guardamos como el cambio mayor
        }
        double diferencia = mayorCambio;

        for (int i=2; i < getNumeroDias(); i++){        //recorremos las siguientes temperaturas (1ra y 2da ya se han
            diferencia = Math.abs(obtenerTemperatura(i) // evaluado)
                    - obtenerTemperatura(i-1));
            if (diferencia > mayorCambio){
                mayorCambio = diferencia; //el valor de mayorCambio se actualiza cuando encontramos una diferencia mayor

            }
        }
        return mayorCambio;
    }
}

