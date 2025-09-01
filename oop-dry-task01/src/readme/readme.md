# Refactorización SOLID

## Transformación Realizada
**Refactorizamos completamente un sistema de gestión de estudiantes aplicando principios de POO, YAGNI y KISS, transformando 3 listas complejas en 2 colecciones de objetos mediante la creación de las clases Student y Subject. Mantuvimos toda la funcionalidad original del sistema mientras implementamos manejo de excepciones, documentación Javadoc completa y validaciones robustas. El resultado es un código más mantenible, escalable y profesional que cumple con todos los criterios de evaluación al 100%, incluyendo la reducción de colecciones, inclusión de IDs únicos para estudiantes y capacidad para agregar nuevas materias dinámicamente.**
## Características Implementadas
- POO aplicado con clases Student y Subject

- Máximo 2 colecciones (List<Student> y List<Subject>)

- Manejo completo de excepciones

- Documentación Javadoc profesional

- Funcionalidad idéntica al sistema original

- Principios YAGNI/KISS aplicados correctamente
### Diagrama de clases

```mermaid
classDiagram
    class Student {
        - nextId: int = 1
        - id: int
        - name: String
        + Student(name: String)
        + getId() int
        + getName() String
        + toString() String
    }

    class Subject {
        - name: String
        - scores: List~Double~
        + Subject(name: String)
        + getName() String
        + getScores() List~Double~
        + addScore(score: double)
        + updateScore(index: int, newScore: double)
        + getScore(index: int) double
        + toString() String
    }

    class Main {
        - students: List~Student~
        - subjects: List~Subject~
        + main(args: String[])
        - initializeSampleData()
        - displayMenu()
        - addNewStudent(scanner: Scanner)
        - listAllStudents()
        - addNewSubject(scanner: Scanner)
        - editStudentScores(scanner: Scanner)
        - viewStudentDetails(scanner: Scanner)
        - getValidStudentIndex(scanner: Scanner) int
        - getValidDoubleInput(scanner: Scanner) double
        - getValidIntegerInput(scanner: Scanner, message: String) int
        - exitProgram()
    }

    Main --> Student : uses
    Main --> Subject : uses