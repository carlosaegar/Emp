public class Main {
    public static void main(String[] args) {

        Emp miEmpleado = new Emp("María Rodríguez", 2500.0, "Ventas");
        miEmpleado.mostrarInformacion();

        // setters
        miEmpleado.setNombre("Luis Fernández");
        miEmpleado.setSalario(2800.0);  // Válido
        miEmpleado.setDepartamento("Marketing");

        // fallo por saldo negativo
        miEmpleado.setSalario(-500.0);

        // Mostrar información
        System.out.println("\nDespués de modificar:");
        miEmpleado.mostrarInformacion();

        //  getters
        System.out.println("\nNombre obtenido: " + miEmpleado.getNombre());
    }
}
