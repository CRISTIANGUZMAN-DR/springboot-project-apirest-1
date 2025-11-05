package com.cguzman.springboot_project_one.entity;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "Users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(length = 100)
    private String correo;

    @Column(length = 50)
    private String telefono;

    @Column(length = 100)
    private String nombre;
    @Column(name = "fecha_registro")
    private Date fechaRegistro;
    private boolean activo;

    @ManyToOne
    @JoinColumn(name = "rol_id")
    private Role rol;

    public User(){

    }

    public User(String nombre, String correo, String telefono){
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
    }

    public User(String nombre, String correo, String telefono, boolean activo){
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        this.activo = activo;
    }

    public int getId() { return id; }

    public void setId(Integer id) { this.id = id; }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }

    public void setCorreo(String correo) { this.correo = correo; }

    public String getTelefono() { return telefono; }

    public void setTelefono(String telefono) { this.telefono = telefono; }

    public Date getFechaRegistro() { return fechaRegistro; }

    public void setFechaRegistro(Date fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public boolean isActivo() { return activo; }

    public void setActivo(boolean activo) { this.activo = activo; }

    public Role getRol() { return rol; }

    public void setRol(Role rol) { this.rol = rol; }
}
