/**
 * Representa a una persona registrada en el sistema postal, la cual puede actuar
 * como remitente o como destinatario dentro de una guia de envio.
 *  * 
 * @author Nicolás Bustos Puente / 427340976
 * @version 2.0
 */
public class Persona {


    // 1. ATRIBUTOS

    /*
     PARTE 2 (DISENO ABIERTO):
     Define los atributos privados, constructores, getters/setters y metodos necesarios
     para modelar a una persona considerando al menos:
     - Un identificador corto unico
     - Nombre completo.
     - Ubicacion (ciudad, alcaldia o codigo postal) para distinguir envios locales de foraneos.
     */

    // POR HACER: Declara los atributos que consideres necesarios
    // para representar a la persona (identificador unico, nombre, ubicacion, etc.).
    private String id;
    private String nombre;
    private String direccion;

    // 2. CONSTRUCTORES 

    // POR HACER: Implementa al menos un constructor por omision y un constructor
    // con parametros (aplicando validaciones basicas para evitar cadenas nulas o vacias).
    public Persona(){
      this.id = "ID-000";
      this.nombre = "";
      this.direccion = "";
    }

    public Persona(String id, String nombre, String direccion){
      this.id = (id != null) ? id : "ID-000";
      this.nombre = (nombre != null) ? nombre : "Nombre";
      this.direccion = (direccion != null) ? direccion : "Ciudad, estado, calle, numero, cp";
    }

    // 3. GETTERS, SETTERS Y COLABORACION 

    // POR HACER: Implementa los getters y setters necesarios para tus atributos.
    public String getId() {
      return id;
    }

    public void setId(String id){
      this.id = id;
    }

    public String getNombre(){
      return nombre;
    }

    public void setNombre(String nombre){
      this.nombre = nombre;
    }

    public String getDireccion(){
      return direccion;
    }

    public void setDireccion(String direccion){
      this.direccion = direccion;
    }

    /**
     * Determina si esta persona se encuentra en la misma ubicacion (ciudad o codigo postal)
     * que otra persona recibida como parametro, para saber si un envio entre ambas
     * es local o foraneo.
     * 
     * @param otra La otra persona con quien comparar la ubicacion.
     * @return true si otra no es null y ambas comparten la misma ubicacion; false en caso contrario.
     */
    public boolean mismaUbicacionQue(Persona otra) {
      ((direccion.toLowerCase())equals(otra.getDireccion().toLowerCase()) && otra != null) ? return true : return false;
    }

    /**
     * Determina si este objeto Persona y el recibido como parametro representan
     * a la misma persona comparando su identificador unico.
     * 
     * @param otra La otra persona a comparar.
     * @return true si otra no es null y ambas tienen el mismo identificador; false en caso contrario.
     */
    public boolean esLaMismaPersona(Persona otra) {
      ((id)equals(otra.getId) && otra != null) ? return true : return false;
    }


    // 4. REPRESENTACION TEXTUAL

    /**
     * Devuelve una representacion legible de la persona con sus datos principales.
     * 
     * @return Cadena con el identificador, nombre y ubicacion de la persona.
     */
    public String toString() {
      String representacionTextual = """
        Identificador: %s
        Nombre: %s
        Ubicación: %s
        """.formatted(id, nombre, direccion);
        return representacionTextual;
    }
}
