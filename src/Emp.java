public class Emp {
    // (encapsulamiento)
    private String nombre;
    private double salario;
    private String departamento;


    public Emp(String nombre, double salario, String departamento) {
        this.nombre = nombre;
        this.departamento = departamento;
        if (salario >= 0) {
            this.salario = salario;
        } else {
            System.out.println("Error: El salario no puede ser negativo.");
            this.salario = 0;
        }
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public double getSalario() {
        return salario;
    }

    public String getDepartamento() {
        return departamento;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setSalario(double salario) {
        if (salario >= 0) {
            this.salario = salario;
        } else {
            System.out.println("Error: El salario no puede ser negativo.");
        }
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    // mostrar la información
    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Salario: " + salario);
        System.out.println("Departamento: " + departamento);
    }
}