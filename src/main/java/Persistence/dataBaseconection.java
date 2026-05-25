package Persistence;
import org.xmldb.api.DatabaseManager;
import org.xmldb.api.base.Collection;
import org.xmldb.api.base.Database;

public class dataBaseconection {

    private static final String DRIVER = "org.exist.xmldb.DatabaseImpl";
    private static final String URI = "xmldb:exist://localhost:8080/exist/xmlrpc/db/data_base_hr/data";
    private static final String USER = "admin";
    private static final String PASSWORD = ""; 
    

    public static Collection obtenerConexion() throws Exception {
        Class cl = Class.forName(DRIVER);
        Database database = (Database) cl.getDeclaredConstructor().newInstance();
        database.setProperty("create-database", "true");
        DatabaseManager.registerDatabase(database);
        return DatabaseManager.getCollection(URI, USER, PASSWORD);
    }

    
}

