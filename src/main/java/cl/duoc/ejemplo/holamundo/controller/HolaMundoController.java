package cl.duoc.ejemplo.holamundo.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
//TODO LO QUE TENGA UNA ARROBA (@) ES UNA ANNOTACION
public class HolaMundoController {
    @GetMapping("/HOLA")

    public String holaMundo(){
        return "Monas chinas!";
    }

}
