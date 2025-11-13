package org.example.dao;

import org.example.object.Pelicula;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;

public class PeliculaDAO implements DAO<Pelicula>{

    private DataSource dataSource;

    private final Logger log = Logger.getLogger(PeliculaDAO.class.getName());

    public PeliculaDAO(DataSource dataSource) {
        this.dataSource = dataSource;
        log.info("Inicializando UserDAO");
    }

    @Override
    public Optional<Pelicula> save(Pelicula pelicula) throws SQLException {
        try(Connection conn=dataSource.getConnection();
            PreparedStatement pstmt=conn.prepareStatement("insert into pelicula(id,titulo,genero,año) values (?,?,?,?)")){
            pstmt.setInt(1, pelicula.getId());
            pstmt.setString(2, pelicula.getTitulo());
            pstmt.setString(3, pelicula.getGenero());
            pstmt.setInt(4,pelicula.getAño());
            pstmt.executeUpdate();
            System.out.println("Registro exitoso");
        }

        return Optional.empty();
    }

    @Override
    public Optional<Pelicula> updateFromGenero(String generoNuevo, String generoAntiguo) throws SQLException {
        try(Connection conn=dataSource.getConnection();
        PreparedStatement pstmt=conn.prepareStatement("update pelicula set genero=? where genero=?")){
            pstmt.setString(1, generoNuevo);
            pstmt.setString(2, generoAntiguo);
            pstmt.executeUpdate();
            System.out.println("Cambio exitoso");

        }
        return Optional.empty();
    }

    @Override
    public Integer numOfPeliculas() throws SQLException {
        try(Connection conn=dataSource.getConnection();
        PreparedStatement pstmt=conn.prepareStatement("select count(*) from pelicula")){
            ResultSet rs=pstmt.executeQuery();
            if(rs.next()){
                return rs.getInt(1);
            }
        }
        return 0;
    }
}
