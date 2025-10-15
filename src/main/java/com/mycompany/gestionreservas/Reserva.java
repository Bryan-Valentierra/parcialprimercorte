package com.mycompany.gestionreservas;

public class Reserva {
    private String nombreDelAmigo;
    private String fechaDeLaReserva;
    private String tipoDeEspacio;
    private int cantidadDeHoras;
    private int idUnico;

    public Reserva(String nombre, String fecha, String espacio, int horas, int id) {
        this.nombreDelAmigo = nombre;
        this.fechaDeLaReserva = fecha;
        this.tipoDeEspacio = espacio;
        this.cantidadDeHoras = horas;
        this.idUnico = id;
    }

    public String getNombreDelAmigo() {
        return nombreDelAmigo;
    }

    public void setNombreDelAmigo(String nombreDelAmigo) {
        this.nombreDelAmigo = nombreDelAmigo;
    }

    public String getFechaDeLaReserva() {
        return fechaDeLaReserva;
    }

    public void setFechaDeLaReserva(String fechaDeLaReserva) {
        this.fechaDeLaReserva = fechaDeLaReserva;
    }

    public String getTipoDeEspacio() {
        return tipoDeEspacio;
    }

    public void setTipoDeEspacio(String tipoDeEspacio) {
        this.tipoDeEspacio = tipoDeEspacio;
    }

    public int getCantidadDeHoras() {
        return cantidadDeHoras;
    }

    public void setCantidadDeHoras(int cantidadDeHoras) {
        this.cantidadDeHoras = cantidadDeHoras;
    }
    
    public int getIdUnico() {
        return idUnico;
    }

    public void setIdUnico(int idUnico) {
        this.idUnico = idUnico;
    }
}