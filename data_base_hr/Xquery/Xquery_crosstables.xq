xquery version "3.1";

let $db := doc("/db/data_base_hr/data/hr.xml")
return
<consultas_Xquery>    

    <empleados_location_3>
        {
        for $dept in $db/hr/departments/department[location_id=3]
        return $db/hr/employees/employee[department_id = $dept/@department_id]/(first_name | last_name)
        }
    </empleados_location_3>
    
    <salario_menor_6500>
        {
        for $emp in $db//employee
        where $emp/salary < 6500
        return ($emp/first_name, $db//job[@job_id = $emp/job_id]/job_title)
        }   
        
    </salario_menor_6500>

</consultas_Xquery> 

