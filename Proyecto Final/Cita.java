/**
 * La clase Cita representa una cita agendada para un animal en la veterinaria.
 * Hereda de la clase Entidad para obtener un identificador único.
 */
public class Cita extends Entidad {
    private Animal animal;
    private String fechaHora;
    /**
     * Constructor para crear una nueva instancia de Cita.
     * @param id Identificador único de la cita.
     * @param animal Animal asociado a la cita.
     * @param fechaHora Fecha y hora de la cita.
     */
    public Cita(int id, Animal animal, String fechaHora) {
        super(id);
        this.animal = animal;
        this.fechaHora = fechaHora;
    }
    /**
     * Obtiene el animal asociado a la cita.
     * @return Animal asociado a la cita.
     */
    public Animal getAnimal() {
        return animal;
    }
    /**
     * Establece un nuevo animal asociado a la cita.
     * @param animal Nuevo animal asociado a la cita.
     */
    public void setAnimal(Animal animal) {
        this.animal = animal;
    }
    /**
     * Obtiene la fecha y hora de la cita.
     * @return Fecha y hora de la cita.
     */
    public String getFechaHora() {
        return fechaHora;
    }
    /**
     * Establece una nueva fecha y hora para la cita.
     * @param fechaHora Nueva fecha y hora de la cita.
     */
    public void setFechaHora(String fechaHora) {
        this.fechaHora = fechaHora;
    }
    /**
     * Representación en cadena de la cita, incluyendo su ID, detalles del animal (si existe),
     * y la fecha y hora de la cita.
     * @return Cadena que representa la cita.
     */
    @Override
    public String toString() {
        return "ID Cita: " + super.getId() + ", " + (animal != null ? "ID Animal: " + animal.getId() + ", Nombre Animal: " + animal.getNombre() : "Animal no encontrado") +
                ", Fecha y Hora: " + fechaHora;
    }
}