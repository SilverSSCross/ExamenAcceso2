package org.example;

import org.example.dao.DataProvider;
import org.example.dao.PeliculaDAO;
import org.example.object.Pelicula;
import java.sql.SQLException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() throws SQLException {
        PeliculaDAO pd = new PeliculaDAO(DataProvider.getDataBase());

        //Probar actualizar todos lo generos
        try {
            pd.updateFromGenero("drama", "dramo");
        } catch (Exception e) {
            e.printStackTrace();
        }


        //Probar añadir pelicula
        try {
            Pelicula p = new Pelicula(200, "Amego", "accion", 2003);
            pd.save(p);
        } catch (Exception e) {
            e.printStackTrace();
        }


        //Probar sacar numero de peliculas
        System.out.println("Hay "+pd.numOfPeliculas()+" peliculas");
    }
}
