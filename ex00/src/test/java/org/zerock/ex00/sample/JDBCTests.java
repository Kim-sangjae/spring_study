package org.zerock.ex00.sample;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.DriverManager;

public class JDBCTests {

    @Test
    public void testConnection() throws Exception{
        // db 드라이버
        Class.forName("org.mariadb.jdbc.Driver");
        // url
        Connection connection =  DriverManager.getConnection("jdbc:mariadb://localhost:3306/springdb","springdbuser","springdbuser");


        System.out.println(connection);

        connection.close();


    }
}
