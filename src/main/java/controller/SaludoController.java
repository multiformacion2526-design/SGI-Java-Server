/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 *
 * @author etozo
 */
@RestController
@RequestMapping("/apisaludos")
public class SaludoController {
    
    @GetMapping("/hola")
    public String holaMundo(){
     
        return "Hola Mundo!";
    }
    
     @GetMapping("/holanombre/{nombre}/{edad}")     
    public String holaMundoNombre(@PathVariable String nombre, @PathVariable int edad){
     
        return "Hola Mundo!" + nombre + "Tu edad es: "+ edad;
    }
    

}
