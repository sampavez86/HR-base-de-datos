xquery version "3.1";

<consulta_empleados>

    <resultado_empleados>
        { doc("/db/data_base_hr/data/hr.xml")/hr/employees/employee }
    </resultado_empleados>
    
    <resultado_empleado_3>
        { doc("/db/data_base_hr/data/hr.xml")/hr/employees/employee[@employee_id="3"] }
    </resultado_empleado_3>
    
    <resultado_empleado_1>
        { doc("/db/data_base_hr/data/hr.xml")/hr/employees/employee[@employee_id="1"] }
    </resultado_empleado_1>
    
    <Solo_el_nombre>
        { doc("/db/data_base_hr/data/hr.xml")/hr/employees/employee[@employee_id="2"]/(first_name|last_name)}
    </Solo_el_nombre>

</consulta_empleados>


