package com.example.crudbd;

import java.util.Date;

public class Paciente {

    private String cedula;
    private String nombres;
    private String apellidos;
    private Date fecha_nac;
    private String genero;
    private String telefono;
    private String email;
    private String tiposangre;
    private String alergias;
    private boolean activo = true;

    public String getCedula(){
        return cedula;
    }

    public String getNombres() {
        return nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public Date getFecha_nac() {
        return fecha_nac;
    }

    public String getGenero() {
        return genero;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEmail() {
        return email;
    }

    public String getTipoSangre() {
        return tiposangre;
    }

    public String getAlergias() {
        return alergias;
    }

    public boolean isActivo() {
        return activo;
    }

    public Paciente(String cedula,
                    String nombres,
                    String apellidos,
                    Date fecha_nac,
                    String genero,
                    String telefono,
                    String email,
                    String tiposangre,
                    String alergias,
                    boolean activo){
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.fecha_nac = fecha_nac;
        this.genero = genero;
        this.telefono = telefono;
        this.email = email;
        this.tiposangre = tiposangre;
        this.alergias = alergias;
        this.activo = activo;

    }







}


