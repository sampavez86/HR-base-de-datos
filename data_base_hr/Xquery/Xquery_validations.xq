xquery version "3.1";
import module namespace validation="http://exist-db.org/xquery/validation";

validation:jaxv-report(
    doc("/db/data_base_hr/data/hr.xml"), 
    doc("/db/data_base_hr/schema/hr.xsd")
)


