package pe.edu.upeu.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class Cliente {
    private String idDni;
    private String nombre;
    private String telefono;
    private String email;

}
