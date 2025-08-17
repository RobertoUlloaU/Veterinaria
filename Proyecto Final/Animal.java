/**
 * La clase Animal representa a un ser vivo en la veterinaria.
 * Hereda de la clase Entidad para obtener un identificador único.
 */
public class Animal extends Entidad {
    private String nombre;
    private int edad;
    private String raza;
    private String propietario;
    /**
     * Constructor para crear una nueva instancia de Animal.
     * @param id Identificador único del animal.
     * @param nombre Nombre del animal.
     * @param edad Edad del animal.
     * @param raza Raza a la que pertenece el animal.
     * @param propietario Dueño o propietario del animal.
     */
    public Animal(int id, String nombre, int edad, String raza, String propietario) {
        super(id);
        this.nombre = nombre;
        this.edad = edad;
        this.raza = raza;
        this.propietario = propietario;
    }
    /**
     * Obtiene el nombre del animal.
     * @return Nombre del animal.
     */
    public String getNombre() {
        return nombre;
    }
    /**
     * Establece un nuevo nombre para el animal.
     * @param nombre Nuevo nombre del animal.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    /**
     * Obtiene la edad del animal.
     * @return Edad del animal.
     */
    public int getEdad() {
        return edad;
    }
    /**
     * Establece una nueva edad para el animal.
     * @param edad Nueva edad del animal.
     */
    public void setEdad(int edad) {
        this.edad = edad;
    }
    /**
     * Obtiene la raza a la que pertenece el animal.
     * @return Raza del animal.
     */
    public String getRaza() {
        return raza;
    }
    /**
     * Establece una nueva raza para el animal.
     * @param raza Nueva raza del animal.
     */
    public void setRaza(String raza) {
        this.raza = raza;
    }
    /**
     * Obtiene el propietario o dueño del animal.
     * @return Propietario del animal.
     */

    public String getPropietario() {
        return propietario;
    }
    /**
     * Establece un nuevo propietario para el animal.
     * @param propietario Nuevo propietario del animal.
     */
    public void setPropietario(String propietario) {
        this.propietario = propietario;
    }
    /**
     * Representación en cadena del animal, incluyendo su ID, nombre, edad, raza y propietario.
     * @return Cadena que representa al animal.
     */
    @Override
    public String toString() {
        return super.getId() + ", Nombre: " + nombre + ", Edad: " + edad + ", Raza: " + raza + ", Propietario: " + propietario;
    }
}