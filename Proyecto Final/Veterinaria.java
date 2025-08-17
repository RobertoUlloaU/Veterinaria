import java.io.*;
import java.util.ArrayList;
import java.util.Random;
/**
 * La clase Veterinaria representa la gestión central de animales y citas en una clínica veterinaria.
 * Utiliza listas de animales y citas, junto con métodos para realizar operaciones sobre ellos.
 */
public class Veterinaria {
    protected ArrayList<Animal> animales;
    protected ArrayList<Cita> citas;
    private Random random;
    /**
     * Constructor para crear una nueva instancia de Veterinaria.
     * Carga datos desde un archivo proporcionado al inicio.
     * @param rutaArchivo Ruta del archivo de datos.
     */
    public Veterinaria(String rutaArchivo) {
        this.animales = new ArrayList<>();
        this.citas = new ArrayList<>();
        this.random = new Random();
        cargarDatosDesdeArchivo(rutaArchivo);
    }
    // Métodos para operar sobre animales y citas...
    public void ingresarAnimal(Animal animal) {
        animal.setId(generarIdAleatorio());
        animales.add(animal);
        System.out.println("Animal ingresado con éxito. ID asignado: " + animal.getId());
    }

    public void agendarCita(int idAnimal, Cita cita) {
        Animal animalExistente = buscarAnimalPorId(idAnimal);
        if (animalExistente != null) {
            cita.setId(generarIdAleatorio());
            cita.setAnimal(animalExistente);
            citas.add(cita);
            System.out.println("Cita agendada con éxito. ID asignado: " + cita.getId());
        } else {
            System.out.println("Error: No se encontró el animal con ID " + idAnimal);
        }
    }

    public void eliminarAnimal(int idAnimal) {
        Animal animal = buscarAnimalPorId(idAnimal);
        if (animal != null) {
            animales.remove(animal);
            System.out.println("Animal eliminado con éxito.");
        } else {
            System.out.println("Error: No se encontró un animal con ID " + idAnimal);
        }
    }

    public void eliminarCita(int idCita) {
        Cita cita = buscarCitaPorId(idCita);
        if (cita != null) {
            citas.remove(cita);
            System.out.println("Cita eliminada con éxito.");
        } else {
            System.out.println("Error: No se encontró una cita con ID " + idCita);
        }
    }
    /**
     * Muestra la lista de animales almacenados en la veterinaria.
     */
    public void mostrarAnimales() {
        System.out.println("----- Lista de Animales -----");
        animales.forEach(System.out::println);
    }
    /**
     * Muestra la lista de citas almacenadas en la veterinaria.
     */
    public void mostrarCitas() {
        System.out.println("----- Lista de Citas -----");
        citas.forEach(System.out::println);
    }
    /**
     * Escribe los datos de animales y citas en un archivo proporcionado.
     * @param rutaArchivo Ruta del archivo donde se guardarán los datos.
     */
    public void escribirDatosEnArchivo(String rutaArchivo) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(rutaArchivo))) {
            for (Animal animal : animales) {
                writer.write("Animal," + animal.getId() + "," + animal.getNombre() + "," +
                        animal.getEdad() + "," + animal.getRaza() + "," + animal.getPropietario());
                writer.newLine();
            }

            for (Cita cita : citas) {
                writer.write("Cita," + cita.getId() + "," + (cita.getAnimal() != null ? cita.getAnimal().getId() : "") + "," +
                        cita.getFechaHora());
                writer.newLine();
            }

            System.out.println("Datos escritos en el archivo con éxito.");
        } catch (IOException e) {
            System.out.println("Error al escribir en el archivo: " + e.getMessage());
        }
    }

    private Animal buscarAnimalPorId(int id) {
        return animales.stream().filter(animal -> animal.getId() == id).findFirst().orElse(null);
    }

    private Cita buscarCitaPorId(int id) {
        return citas.stream().filter(cita -> cita.getId() == id).findFirst().orElse(null);
    }

    private int generarIdAleatorio() {
        return random.nextInt(Integer.MAX_VALUE);
    }

    private void cargarDatosDesdeArchivo(String rutaArchivo) {
        animales.clear();
        citas.clear();

        try (BufferedReader reader = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] partes = linea.split(",");
                if (partes[0].equals("Animal")) {
                    Animal animal = new Animal(Integer.parseInt(partes[1]), partes[2],
                            Integer.parseInt(partes[3]), partes[4], partes[5]);
                    animales.add(animal);
                } else if (partes[0].equals("Cita")) {
                    int idCita = Integer.parseInt(partes[1]);
                    int idAnimal = Integer.parseInt(partes[2]);
                    String fechaHora = partes[3];
                    Animal animal = buscarAnimalPorId(idAnimal);
                    if (animal != null) {
                        Cita cita = new Cita(idCita, animal, fechaHora);
                        citas.add(cita);
                    }
                }
            }
            System.out.println("Datos cargados desde el archivo con éxito.");
        } catch (IOException e) {
            System.out.println("Error al leer desde el archivo: " + e.getMessage());
        }
    }
}