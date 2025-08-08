public class Directive extends Employee {
    //Constante que define el tamaño del array
    private final int MAX_EMPLOYEES = 50;

    private String category;
    //Relación de asociacion 0..*(cero a muchos) entre empleado y directivo
    //se crea como atriubto de la clase un array donde guardan los empleados
    private Employee[] employees;

    public Directive(String name, Integer age, Double salary, String category) {
        super(name, age, salary);
        this.category = category;
        //Se inicia el atributo dentro del constructor
        //para este ejemplo, habrá una array de 50 empleados, llamando a la constante
        this.employees = new Employee[MAX_EMPLOYEES];
    }

    public String getCategory() {
        return category;
    }

    //Método para agregar empleados
    public void addEmployee(int index, Employee employee)
    {
        if (index >= 0 && index < MAX_EMPLOYEES) {
            employees[index] = employee;
        } else {
            System.err.println("Indice del empleado inválido");
        }
    }

    public void equipoTrabajo(){
        System.out.printf("El director %s tiene en su equipo a:%n", getName());
        for (int i = 0; i < employees.length; i++) {
           if (employees[i] != null) {
                System.out.printf("%s%n", employees[i].getName());
           }
        }
    }

    @Override
    public void mostrarDatos() {
        System.out.printf("Empleado= nombre: %s, edad: %d, salario: $ %,f, categoria: %s%n",
        getName(),getAge(), getSalary(), getCategory());
    }
    
}