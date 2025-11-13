package org.example.dao;

import com.mysql.cj.jdbc.MysqlDataSource;

import javax.sql.DataSource;
import java.io.IOException;
import java.net.URISyntaxException;
import java.sql.SQLException;

//Crea la conexion
public class DataProvider {
    private static DataSource dataSource;

    public static DataSource getDataBase() {
        if (dataSource == null) {
            var ds=new MysqlDataSource();
            ds.setURL("jdbc:mysql://localhost:3306/GestorPelicula");
            ds.setUser("root");
            ds.setPassword("root");
            dataSource=ds;
        }
        return dataSource;
    }
}
