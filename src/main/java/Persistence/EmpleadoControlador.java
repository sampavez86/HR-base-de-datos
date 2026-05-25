package Persistence;

import Logic.Empleado;
import java.util.ArrayList;
import java.util.List;
import org.xmldb.api.base.Collection;
import org.xmldb.api.base.ResourceIterator;
import org.xmldb.api.base.ResourceSet;
import org.xmldb.api.modules.XPathQueryService;

public class EmpleadoControlador {

    // 1. MÉTODO PARA CONSULTAR Y LLENAR LA TABLA EN SWING (Alineado con tus 8 atributos)
    public List<Empleado> obtenerListaEmpleados() throws Exception {
        List<Empleado> lista = new ArrayList<>();
        Collection col = null;
        try {
            col = dataBaseconection.obtenerConexion();
            XPathQueryService servicio = (XPathQueryService) col.getService("XPathQueryService", "1.0");

            // XQuery: Extrae tus 8 campos en el orden exacto solicitado
            String xquery
                    = "xquery version \"3.1\";\n"
                    + "let $db := doc(\"/db/data_base_hr/data/hr.xml\")\n"
                    + "return\n"
                    + "for $emp in $db//employee\n"
                    + "let $cargo := $db//job[@job_id = $emp/job_id]/job_title/text()\n"
                    + "return concat($emp/@employee_id, '|', $emp/first_name, '|', $emp/last_name, '|', $emp/email, '|', $emp/phone_number, '|', $emp/hire_date, '|', $cargo, '|', $emp/salary)";

            ResourceSet resultado = servicio.query(xquery);
            ResourceIterator i = resultado.getIterator();

            while (i.hasMoreResources()) {
                String linea = (String) i.nextResource().getContent();
                String[] datos = linea.split("\\|");

                // Construimos el objeto respetando de forma milimétrica tu constructor de 8 campos
                Empleado e = new Empleado(
                        datos[0], // id
                        datos[1], // nombre
                        datos[2], // apellido
                        datos[3], // email
                        datos[4], // telefono
                        datos[5], // fecha
                        datos[6], // cargo
                        Double.parseDouble(datos[7]) // salario
                );
                lista.add(e);
            }
            return lista;
        } finally {
            if (col != null) {
                col.close();
            }
        }
    }

    // 2. MÉTODO PARA ELIMINAR UN EMPLEADO POR ID
    public void eliminarEmpleado(String idEmpleado) throws Exception {
        Collection col = null;
        try {
            col = dataBaseconection.obtenerConexion();
            XPathQueryService servicio = (XPathQueryService) col.getService("XPathQueryService", "1.0");
            String xqueryUpdate = String.format("update delete //employee[@employee_id='%s']", idEmpleado);
            servicio.query(xqueryUpdate);
        } finally {
            if (col != null) {
                col.close();
            }
        }
    }

    // 3. MÉTODO PARA REEMPLAZAR EL EMPLEADO COMPLETO (EDITAR DINÁMICO)
    public void actualizarEmpleadoCompleto(Empleado emp) throws Exception {
        Collection col = null;
        try {
            col = dataBaseconection.obtenerConexion();
            XPathQueryService servicio = (XPathQueryService) col.getService("XPathQueryService", "1.0");

            // Armamos el bloque XML con valores dinámicos. El depto queda en 2 por defecto para tu XML
            String xmlModificado = String.format(
                "<employee employee_id='%s'>" +
                "<first_name>%s</first_name>" +
                "<last_name>%s</last_name>" +
                "<email>%s</email>" +
                "<phone_number>%s</phone_number>" +
                "<hire_date>%s</hire_date>" + 
                "<job_id>%s</job_id>" +
                "<salary>%s</salary>" +
                "<department_id>%s</department_id>" + 
                "</employee>", 
                emp.getId(), emp.getNombre(), emp.getApellido(), 
                emp.getEmail(), emp.getTelefono(), emp.getFecha(), 
                emp.getCargo(), emp.getSalario(), "2"
            );

            // Orden de XQuery Update que reemplaza el nodo viejo por el nuevo bloque XML procesado
            String xqueryUpdate = String.format(
                "update replace //employee[@employee_id='%s'] with %s", 
                emp.getId(), xmlModificado
            );
            
            servicio.query(xqueryUpdate);

        } finally {
            if (col != null) col.close();
        }
    }
}
