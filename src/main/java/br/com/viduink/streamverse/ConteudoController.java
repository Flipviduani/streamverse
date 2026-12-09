package br.com.viduink.streamverse;

import org.springframework.web.bind.annotation.RestController;

@RestController
public class ConteudoController {

    
    public String helloworld(){
        return "Minha primeira API";
    }
}
