public class Enterprise {
    private String name;
    //Relación de composicion(los empleados componen un empresa
    private Employee[] employees;
    //Relación de agregacion entre clientes y empresa
    private Client[] clients;

    public Enterprise(String name){
        this.name = name;

        //las realciones se inicializan en el constructor
        this.employees = new Employee[50];
        this.clients = new Client[100];
    }

    public String getName(){
        return name;
    }
    //getter para obtener los clientes
    public Client[] getClients() {
        return clients;
    }
    //gettes para obtener los empleados
    public Employee[] getEmployees() {
        return employees;
    }
    //Metodo para agragar empleados
    public void addEmployee(int index, Employee employee){
        if (employees[index] == null) {
            employees[index] = employee;
            System.out.printf("Empleado agregado satisfactoriamente en la posicion %d%n", index);
        } else {
            System.err.println("Ya hay un empleado almacenado en este indice");

        }
    }
    //Método para agregar clientes
    public void addClient(int index, Client client){
        if (clients[index] == null ) {
            clients[index] = client;
            System.out.printf("Cliente agregado satisfactoriamente en la posicion %d%n", index);
        } else {
            System.err.println("Ya hay un cliente almacenado en este indice");
        }
    }
}
