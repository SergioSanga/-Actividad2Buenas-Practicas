import model.Student;
import model.Subject;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static List<Student> students = new ArrayList<>();
    private static List<Subject> subjects = new ArrayList<>();

    public static void main(String[] args) {
        initializeSampleData();
        Scanner scanner = new Scanner(System.in);
        int option = 0;

        System.out.println("=== Student Management System ===");

        while (option != 6) {
            displayMenu();
            option = getValidIntegerInput(scanner, "Choose option: ");

            switch (option) {
                case 1: addNewStudent(scanner); break;
                case 2: listAllStudents(); break;
                case 3: addNewSubject(scanner); break;
                case 4: editStudentScores(scanner); break;
                case 5: viewStudentDetails(scanner); break;
                case 6: exitProgram(); break;
                default: System.out.println("Invalid option. Please try again.");
            }
        }

        scanner.close();
    }

    /**
     * Inicializa los datos de ejemplo del sistema
     */
    private static void initializeSampleData() {
        // Crear estudiantes
        students.add(new Student("Gery"));
        students.add(new Student("Joel"));
        students.add(new Student("Carmen"));
        students.add(new Student("Lia"));
        students.add(new Student("Phill"));

        // Crear materias con sus calificaciones
        Subject programming = new Subject("Programming");
        programming.addScore(67.0);
        programming.addScore(80.0);
        programming.addScore(90.5);
        programming.addScore(75.3);
        programming.addScore(70.0);

        Subject database = new Subject("DataBase");
        database.addScore(70.0);
        database.addScore(85.0);
        database.addScore(65.5);
        database.addScore(75.3);
        database.addScore(80.0);

        Subject language = new Subject("Language");
        language.addScore(69.0);
        language.addScore(85.0);
        language.addScore(95.5);
        language.addScore(85.3);
        language.addScore(74.0);

        subjects.add(programming);
        subjects.add(database);
        subjects.add(language);
    }

    /**
     * Muestra el menú principal
     */
    private static void displayMenu() {
        System.out.println("\n1. New student");
        System.out.println("2. List students");
        System.out.println("3. Add subject");
        System.out.println("4. Edit scores");
        System.out.println("5. View student");
        System.out.println("6. Exit");
    }

    /**
     * Agrega un nuevo estudiante al sistema
     * @param scanner Scanner para entrada de datos
     */
    private static void addNewStudent(Scanner scanner) {
        System.out.print("Insert name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Error: Name cannot be empty.");
            return;
        }

        Student newStudent = new Student(name);
        students.add(newStudent);

        // Agregar calificación por defecto (0.0) en todas las materias
        for (Subject subject : subjects) {
            subject.addScore(0.0);
        }

        System.out.println("Student '" + name + "' added successfully with ID: " + newStudent.getId());
    }

    /**
     * Lista todos los estudiantes con sus calificaciones
     */
    private static void listAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }

        for (int i = 0; i < students.size(); i++) {
            Student student = students.get(i);
            System.out.print("Name: " + student.getName());

            for (Subject subject : subjects) {
                System.out.print(" " + subject.getName() + ": " + subject.getScore(i));
            }
            System.out.println();
        }
    }

    /**
     * Agrega una nueva materia al sistema
     * @param scanner Scanner para entrada de datos
     */
    private static void addNewSubject(Scanner scanner) {
        System.out.print("Subject name: ");
        String subjectName = scanner.nextLine().trim();

        if (subjectName.isEmpty()) {
            System.out.println("Error: Subject name cannot be empty.");
            return;
        }

        Subject newSubject = new Subject(subjectName);

        // Inicializar calificaciones para todos los estudiantes
        for (int i = 0; i < students.size(); i++) {
            newSubject.addScore(0.0);
        }

        subjects.add(newSubject);
        System.out.println("Subject '" + subjectName + "' added successfully!");
    }

    /**
     * Edita las calificaciones de un estudiante
     * @param scanner Scanner para entrada de datos
     */
    private static void editStudentScores(Scanner scanner) {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        int studentIndex = getValidStudentIndex(scanner);
        if (studentIndex == -1) return;

        Student student = students.get(studentIndex);
        System.out.println("Editing scores for: " + student.getName());

        for (int i = 0; i < subjects.size(); i++) {
            Subject subject = subjects.get(i);
            double currentScore = subject.getScore(studentIndex);

            System.out.print(subject.getName() + " Current score: " + currentScore + "\nnew Score: ");
            double newScore = getValidDoubleInput(scanner);

            subject.updateScore(studentIndex, newScore);
        }

        System.out.println("Scores updated successfully!");
    }

    /**
     * Muestra los detalles y promedio de un estudiante
     * @param scanner Scanner para entrada de datos
     */
    private static void viewStudentDetails(Scanner scanner) {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        int studentIndex = getValidStudentIndex(scanner);
        if (studentIndex == -1) return;

        Student student = students.get(studentIndex);
        System.out.println(student.getName());

        double total = 0.0;
        for (int i = 0; i < subjects.size(); i++) {
            Subject subject = subjects.get(i);
            double score = subject.getScore(studentIndex);
            System.out.println(subject.getName() + ": " + score + " ");
            total += score;
        }

        double average = subjects.isEmpty() ? 0.0 : total / subjects.size();
        System.out.println("Average: " + average);
    }

    /**
     * Obtiene un índice válido de estudiante
     * @param scanner Scanner para entrada de datos
     * @return Índice válido o -1 si es inválido
     */
    private static int getValidStudentIndex(Scanner scanner) {
        System.out.print("Select student index: ");
        try {
            int index = Integer.parseInt(scanner.nextLine());
            if (index >= 0 && index < students.size()) {
                return index;
            } else {
                System.out.println("Error: Invalid index. Available indices: 0 to " + (students.size() - 1));
                return -1;
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number.");
            return -1;
        }
    }

    /**
     * Obtiene una entrada double válida
     * @param scanner Scanner para entrada de datos
     * @return Valor double válido
     */
    private static double getValidDoubleInput(Scanner scanner) {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number: ");
            }
        }
    }

    /**
     * Obtiene una entrada integer válida
     * @param scanner Scanner para entrada de datos
     * @param message Mensaje a mostrar
     * @return Valor integer válido
     */
    private static int getValidIntegerInput(Scanner scanner, String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number (1-6).");
            }
        }
    }

    /**
     * Finaliza el programa
     */
    private static void exitProgram() {
        System.out.println("Exiting program. Goodbye!");
    }
}