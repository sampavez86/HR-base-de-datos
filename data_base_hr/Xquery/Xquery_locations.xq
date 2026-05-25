xquery version "3.1";
<consultas_locations>
    <locations>
    { doc("/db/data_base_hr/data/hr.xml")/hr/locations}
    </locations>
    
    <solo_colombia>
        { doc("/db/data_base_hr/data/hr.xml")/hr/locations/location[country_id=1]/city}
    </solo_colombia>
</consultas_locations>    



