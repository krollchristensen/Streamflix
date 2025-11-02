package org.example.streamflix;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 * Db-lag: Én opgave — levere en åben JDBC Connection.
 * Hvorfor? Ét sted at ændre URL/USER/PASS og nemt at genbruge.
 */
public class Db {
    // TODO: Skift USER og PASS til jeres miljø.
    // URL forklaring:
    //  - host: localhost
    //  - port: 3306 (MySQL standard)
    //  - db: streamflix
    //  - useSSL=false, allowPublicKeyRetrieval=true: praktiske flags ifm. lokale opsætninger
    //  - serverTimezone=UTC: undgår tidszone-warnings
    private static final String URL =
        "jdbc:mysql://localhost:3306/streamflix?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "";

    /**
     * Opretter en forbindelse til databasen.
     * try-with-resources sker i kaldende kode (service), så vi lukker ikke her.
     */
    public Connection get() throws Exception {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
