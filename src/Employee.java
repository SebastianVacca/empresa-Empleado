public class Employee extends Person{
    private Double salary;
    //implementacion de relacion 0..1 (cero o uno)entre directivo y empleados
    private Directive manager;


    public Employee(String name, Integer age, Double salary) {
        super(name, age);
        this.salary = salary;
    }

    public Double getSalary() {
        return salary;
    }

    //Metodo para obtener el manager, que es el Directivo
    public Directive getManager() {
        return manager;
    }
    //Método para editar el manager o directivo
    public void setManager(Directive manager) {
        this.manager = manager;
    }

    @Override
    public void mostrarDatos() {
        System.out.printf("Empleado= nombre: %s, edad: %d, salario: $ %,f%n",
        getName(),getAge(), getSalary());
    }

    
}
