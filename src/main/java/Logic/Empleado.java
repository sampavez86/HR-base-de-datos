package Logic;

public class Empleado {
    
    private String id;
    private String nombre;
    private String apellido; 
    private String email;
    private String telefono;
    private String fecha; // Fecha de contratación
    private String cargo;
    private double salario;

    // Constructor vacío obligatorio
    public Empleado() {
    }

    // CONSTRUCTOR CORREGIDO: 8 parámetros alineados quirúrgicamente con la consulta
    public Empleado(String id, String nombre, String apellido, String email, String telefono, String fecha, String cargo, double salario) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.telefono = telefono;
        this.fecha = fecha;
        this.cargo = cargo;
        this.salario = salario;
    }

    // GETTERS Y SETTERS EN ORDEN
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }

    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }
}
