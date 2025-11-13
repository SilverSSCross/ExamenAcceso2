package org.example.object;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class Pelicula implements Serializable {
    private int id;
    private String titulo;
    private String genero;
    private int año;

    @Override
    public String toString() {
        return "Pelicula(titulo=" + titulo + ", genero=" + genero + ", año=" + año + ")";
    }
}
