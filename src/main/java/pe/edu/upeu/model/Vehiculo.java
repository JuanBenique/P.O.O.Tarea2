package pe.edu.upeu.model;

import lombok.Data;
import pe.edu.upeu.enums.TipoVehiculo;
@Data

public class Vehiculo {
    private String id;
    private String marca;
    private String modelo;
    private int anho;
    private double precioBase;
   // private int Kilometro;
    private boolean disponible;
    private TipoVehiculo tipo;

    public Vehiculo(String id, int anho, boolean disponible, double precioBase, String marca, String modelo, TipoVehiculo tipo) {
        this.id = id;
        this.anho = anho;
        this.disponible = disponible;
        this.precioBase = precioBase;
        this.marca = marca;
        this.modelo = modelo;
        this.tipo = tipo;
        this.disponible=true;
    }
}
