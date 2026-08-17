/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.s10_psagua_tarea.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "artistas")
public class Artista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_artista")
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(name = "pais_origen", length = 50)
    private String paisOrigen;

    @Column(name = "genero_musical", nullable = false, length = 50)
    private String generoMusical;

    @OneToMany(mappedBy = "artista", cascade = CascadeType.ALL)
    private List<Discos> discos;

    public Artista() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getPaisOrigen() { return paisOrigen; }
    public void setPaisOrigen(String paisOrigen) { this.paisOrigen = paisOrigen; }
    public String getGeneroMusical() { return generoMusical; }
    public void setGeneroMusical(String generoMusical) { this.generoMusical = generoMusical; }
    public List<Discos> getDiscos() { return discos; }
    public void setDiscos(List<Discos> discos) { this.discos = discos; }
}