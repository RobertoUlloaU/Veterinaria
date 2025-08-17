import java.util.Scanner;
/**
 * La clase Main es la entrada principal del programa veterinario. Gestiona el menú y las interacciones del usuario.
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Veterinaria veterinaria = new Veterinaria("C:\\Users\\Usuario\\Desktop\\Archivos\\veterinaria.txt");

        while (true) {
            System.out.println("----- Menú Principal -----");
            System.out.println("1. Ingresar Animal");
            System.out.println("2. Agendar Cita");
            System.out.println("3. Mostrar Animales");
            System.out.println("4. Mostrar Citas");
            System.out.println("5. Eliminar Animal o Cita");
            System.out.println("6. Guardar en Archivo");
            System.out.println("7. Salir");
            System.out.print("Ingrese la opción: ");

            int opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar el buffer

            switch (opcion) {
                case 1:
                    // Capturar datos del nuevo animal y agregarlo a la veterinaria.
                    System.out.println("----- Ingresar Animal -----");
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Edad: ");
                    int edad = scanner.nextInt();
                    scanner.nextLine(); // Limpiar el buffer
                    System.out.print("Raza: ");
                    String raza = scanner.nextLine();
                    System.out.print("Propietario: ");
                    String propietario = scanner.nextLine();

                    Animal nuevoAnimal = new Animal(0, nombre, edad, raza, propietario);
                    veterinaria.ingresarAnimal(nuevoAnimal);
                    break;

                case 2:
                    // Mostrar lista de animales y agendar una cita.
                    System.out.println("----- Agendar Cita -----");
                    veterinaria.mostrarAnimales();
                    System.out.print("Ingrese el ID del animal para agendar la cita: ");
                    int idAnimalCita = scanner.nextInt();
                    scanner.nextLine(); // Limpiar el buffer
                    System.out.print("Ingrese la fecha y hora de la cita: ");
                    String fechaHora = scanner.nextLine();

                    Cita nuevaCita = new Cita(0, null, fechaHora);
                    veterinaria.agendarCita(idAnimalCita, nuevaCita);
                    break;

                case 3:
                    // Mostrar lista de animales.
                    veterinaria.mostrarAnimales();
                    break;

                case 4:
                    // Mostrar lista de citas.
                    veterinaria.mostrarCitas();
                    break;

                case 5:
                    // Permitir al usuario elegir eliminar animal o cita y realizar la operación correspondiente.
                    System.out.println("----- Eliminar Animal o Cita -----");
                    System.out.println("1. Eliminar Animal");
                    System.out.println("2. Eliminar Cita");
                    System.out.print("Ingrese la opción: ");
                    int opcionEliminar = scanner.nextInt();
                    scanner.nextLine(); // Limpiar el buffer

                    switch (opcionEliminar) {
                        case 1:
                            System.out.print("Ingrese el ID del animal a eliminar: ");
                            int idAnimalEliminar = scanner.nextInt();
                            scanner.nextLine(); // Limpiar el buffer
                            veterinaria.eliminarAnimal(idAnimalEliminar);
                            break;

                        case 2:
                            System.out.print("Ingrese el ID de la cita a eliminar: ");
                            int idCitaEliminar = scanner.nextInt();
                            scanner.nextLine(); // Limpiar el buffer
                            veterinaria.eliminarCita(idCitaEliminar);
                            break;

                        default:
                            System.out.println("Opción no válida. Por favor, ingrese una opción válida.");
                            break;
                    }
                    break;

                case 6:
                    // Guardar datos en un archivo.
                    System.out.println("----- Guardar en Archivo -----");
                    veterinaria.escribirDatosEnArchivo("C:\\Users\\Usuario\\Desktop\\Archivos\\veterinaria.txt");
                    System.out.println("Datos guardados en el archivo.");
                    break;

                case 7:
                    System.out.println("¡Hasta luego!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Opción no válida. Por favor, ingrese una opción válida.");
                    break;
            }
        }
    }
}












/*import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Veterinaria veterinaria = new Veterinaria("C:\\Users\\Usuario\\Desktop\\Archivos\\veterinaria.txt");

        while (true) {
            System.out.println("----- Menú Principal -----");
            System.out.println("1. Ingresar Animal");
            System.out.println("2. Agendar Cita");
            System.out.println("3. Mostrar Animales");
            System.out.println("4. Mostrar Citas");
            System.out.println("5. Guardar en Archivo");
            System.out.println("6. Salir");
            System.out.print("Ingrese la opción: ");

            int opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar el buffer

            switch (opcion) {
                case 1:
                    System.out.println("----- Ingresar Animal -----");
                    System.out.print("Ingrese el ID del animal: ");
                    int idAnimal = scanner.nextInt();
                    scanner.nextLine(); // Limpiar el buffer
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Edad: ");
                    int edad = scanner.nextInt();
                    scanner.nextLine(); // Limpiar el buffer
                    System.out.print("Raza: ");
                    String raza = scanner.nextLine();
                    System.out.print("Propietario: ");
                    String propietario = scanner.nextLine();

                    Animal nuevoAnimal = new Animal(idAnimal, nombre, edad, raza, propietario);
                    veterinaria.ingresarAnimal(nuevoAnimal);
                    break;

                case 2:
                    System.out.println("----- Agendar Cita -----");
                    veterinaria.mostrarAnimales();
                    System.out.print("Ingrese el ID del animal para agendar la cita: ");
                    int idAnimalCita = scanner.nextInt();
                    scanner.nextLine(); // Limpiar el buffer
                    System.out.print("Ingrese la fecha y hora de la cita: ");
                    String fechaHora = scanner.nextLine();

                    Cita nuevaCita = new Cita(0, null, fechaHora);
                    veterinaria.agendarCita(idAnimalCita, nuevaCita);
                    break;

                case 3:
                    veterinaria.mostrarAnimales();
                    break;

                case 4:
                    veterinaria.mostrarCitas();
                    break;

                case 5:
                    System.out.println("Guardando datos en el archivo.");
                    veterinaria.escribirDatosEnArchivo("C:\\Users\\Usuario\\Desktop\\Archivos\\veterinaria.txt");
                    System.out.println("Datos guardados en el archivo.");
                    break;

                case 6:
                    System.out.println("¡Hasta luego!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Opción no válida. Por favor, ingrese una opción válida.");
                    break;
            }
        }
    }
}
*/










/*import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Veterinaria veterinaria = new Veterinaria("C:\\Users\\Usuario\\Desktop\\Archivos\\veterinaria.txt");

        while (true) {
            System.out.println("----- Menú Principal -----");
            System.out.println("1. Ingresar Animal");
            System.out.println("2. Agendar Cita");
            System.out.println("3. Mostrar Animales");
            System.out.println("4. Mostrar Citas");
            System.out.println("5. Guardar y Salir");
            System.out.print("Ingrese la opción: ");

            int opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar el buffer

            switch (opcion) {
                case 1:
                    System.out.println("----- Ingresar Animal -----");
                    System.out.print("ID: ");
                    int idAnimal = scanner.nextInt();
                    scanner.nextLine(); // Limpiar el buffer
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Edad: ");
                    int edad = scanner.nextInt();
                    scanner.nextLine(); // Limpiar el buffer
                    System.out.print("Raza: ");
                    String raza = scanner.nextLine();
                    System.out.print("Propietario: ");
                    String propietario = scanner.nextLine();

                    Animal nuevoAnimal = new Animal(idAnimal, nombre, edad, raza, propietario);
                    veterinaria.ingresarAnimal(nuevoAnimal);
                    System.out.println("Animal ingresado con éxito.");
                    break;

                case 2:
                    System.out.println("----- Agendar Cita -----");
                    veterinaria.mostrarAnimales();
                    System.out.print("Ingrese el ID del animal para agendar la cita: ");
                    int idAnimalCita = scanner.nextInt();
                    scanner.nextLine(); // Limpiar el buffer
                    System.out.print("Ingrese la fecha y hora de la cita: ");
                    String fechaHora = scanner.nextLine();

                    // Buscar el animal por ID
                    Animal animalSeleccionado = null;
                    for (Animal animal : veterinaria.animales) {
                        if (animal.getId() == idAnimalCita) {
                            animalSeleccionado = animal;
                            break;
                        }
                    }

                    if (animalSeleccionado != null) {
                        Cita nuevaCita = new Cita(idAnimalCita, animalSeleccionado, fechaHora);
                        veterinaria.agendarCita(nuevaCita);
                        System.out.println("Cita agendada con éxito.");
                    } else {
                        System.out.println("No se encontró un animal con ese ID.");
                    }
                    break;

                case 3:
                    veterinaria.mostrarAnimales();
                    break;

                case 4:
                    veterinaria.mostrarCitas();
                    break;

                case 5:
                    System.out.println("Guardando datos en el archivo. ¡Hasta luego!");
                    veterinaria.escribirDatosEnArchivo("C:\\Users\\Usuario\\Desktop\\Archivos\\veterinaria.txt");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Opción no válida. Por favor, ingrese una opción válida.");
                    break;
            }
        }
    }
}

*/



/*import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Veterinaria veterinaria = new Veterinaria();

        while (true) {
            System.out.println("----- Menú Principal -----");
            System.out.println("1. Ingresar Animal");
            System.out.println("2. Agendar Cita");
            System.out.println("3. Mostrar Animales");
            System.out.println("4. Mostrar Citas");
            System.out.println("5. Salir");
            System.out.print("Ingrese la opción: ");

            int opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar el buffer

            switch (opcion) {
                case 1:
                    System.out.println("----- Ingresar Animal -----");
                    System.out.print("ID: ");
                    int idAnimal = scanner.nextInt();
                    scanner.nextLine(); // Limpiar el buffer
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Edad: ");
                    int edad = scanner.nextInt();
                    scanner.nextLine(); // Limpiar el buffer
                    System.out.print("Raza: ");
                    String raza = scanner.nextLine();
                    System.out.print("Propietario: ");
                    String propietario = scanner.nextLine();

                    Animal nuevoAnimal = new Animal(idAnimal, nombre, edad, raza, propietario);
                    veterinaria.ingresarAnimal(nuevoAnimal);
                    System.out.println("Animal ingresado con éxito.");
                    break;

                case 2:
                    System.out.println("----- Agendar Cita -----");
                    veterinaria.mostrarAnimales();
                    System.out.print("Ingrese el ID del animal para agendar la cita: ");
                    int idAnimalCita = scanner.nextInt();
                    scanner.nextLine(); // Limpiar el buffer
                    System.out.print("Ingrese la fecha y hora de la cita: ");
                    String fechaHora = scanner.nextLine();

                    // Buscar el animal por ID
                    Animal animalSeleccionado = null;
                    for (Animal animal : veterinaria.animales) {
                        if (animal.getId() == idAnimalCita) {
                            animalSeleccionado = animal;
                            break;
                        }
                    }

                    if (animalSeleccionado != null) {
                        Cita nuevaCita = new Cita(idAnimalCita, animalSeleccionado, fechaHora);
                        veterinaria.agendarCita(nuevaCita);
                        System.out.println("Cita agendada con éxito.");
                    } else {
                        System.out.println("No se encontró un animal con ese ID.");
                    }
                    break;

                case 3:
                    veterinaria.mostrarAnimales();
                    break;

                case 4:
                    veterinaria.mostrarCitas();
                    break;

                case 5:
                    System.out.println("Saliendo del programa. ¡Hasta luego!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Opción no válida. Por favor, ingrese una opción válida.");
                    break;
            }
        }
    }
}
*/