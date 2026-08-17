/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.s10_psagua_tarea.repository;

import com.mycompany.s10_psagua_tarea.model.Artista;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author pri
 */
@Repository
public interface ArtistaRepository extends JpaRepository<Artista, Long> {
}
    

