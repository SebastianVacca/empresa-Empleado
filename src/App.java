public class App {
    public static void main(String[] args) throws Exception {
        /*
         * Se empiezan a hacer pruebas y a crear diferentes objetos 
         * para observar el comportamiento de los mismos
         */

         //se instancias una empresa de la Clase Enterprise
         var company = new Enterprise("Pragma");
         //Se crea un director
         var director = new Directive("Juan", 28, 5000d, "Director");
         //se lanza el metodo addEmployee donde se especifica el indice y se envia el objeto director
         company.addEmployee(0, director);
         //instancia de un empleado
         var luisa = new Employee("Luisa", 20, 1000d);
         var samuel = new Employee("Samuel", 18, 1000d);
         //se agregan os objetos a la compañia
         company.addEmployee(1, luisa);
         company.addEmployee(2, samuel);
         //al objeto luisa y samuel se le desgina su director
         luisa.setManager(director);
         samuel.setManager(director);
         //el objeto director agrega al objeto luisa y samuel en su lista de empleados
         director.addEmployee(0, luisa);
         director.addEmployee(1, samuel);

         //crearcion de un cliente
         var cliente = new Client("Francisco", 30, "123456789");
         company.addClient(0, cliente);

         //mostarndo los datos de los objetos
         director.mostrarDatos();

         //mostrandto todos los empleados
         var employees = company.getEmployees();
         for (int i = 0; i < employees.length; i++) {
            if (employees[i] != null) {
                employees[i].mostrarDatos();
            } 
         }

         //mostrando todos los clientes
         var clients = company.getClients();
         for (int i = 0; i < employees.length; i++) {
            if (clients[i] != null) {
                clients[i].mostrarDatos();
            }
         }

         //mostarndo equipo de trabajo
         director.equipoTrabajo();




         

         


    }
}
