/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.superheroespu;

import dao.ISuperHeroeDAO;
import dao.SuperHeroeDAO;
import entity.IdentidadSecreta;
import entity.SuperHeroe;
import entity.Universo;

/**
 *
 * @author LABORATORIOS
 */
public class SuperHeroesPU {

    public static void main(String[] args) {
        ISuperHeroeDAO dao = new SuperHeroeDAO();
        
        //Insertar superheroes de prueba
        SuperHeroe spiderman = new SuperHeroe(
        "Spider-Man",
        Universo.MARVEL,
        new IdentidadSecreta("Peter Parker", "New York", "Fotografo"),
        "Un gran poder conlleva una gran responsabilidad");
        
        SuperHeroe batman = new SuperHeroe(
        "Batman",
        Universo.DC,
        new IdentidadSecreta("Bruce Wayne", "Gotham", "Empresario"),
        "Soy la venganza");
        
        SuperHeroe goku = new SuperHeroe(
        "Goku",
        Universo.INDEPENDIENTE,
        new IdentidadSecreta("Kakarotto", "Tierra", "Guerrero"),
        "Kamehameha!");
        
        dao.insertar(spiderman);
        dao.insertar(batman);
        dao.insertar(goku);
        
        //Listar a los superheroes
        System.out.println(dao.listar());
        
        //Modificar un superheroe
        SuperHeroe batmanBD = dao.buscar(batman.getId());
        batmanBD.getIdentidadSecreta().setCiudad("Ciudad Gótica");
        dao.actualizar(batmanBD);
        System.out.println(dao.listar());
        
        //Eliminar un superheroe
        dao.eliminar(spiderman.getId());
        System.out.println(dao.listar());
    }
}
