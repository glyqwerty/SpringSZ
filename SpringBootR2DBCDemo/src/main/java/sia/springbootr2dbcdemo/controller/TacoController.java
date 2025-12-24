package sia.springbootr2dbcdemo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import sia.springbootr2dbcdemo.domain.Taco;
import sia.springbootr2dbcdemo.repository.TacoRepository;

@RestController
@RequestMapping(path = "/api/tacos",produces = "application/json")
@CrossOrigin(origins = "*")
public class TacoController {
    @Autowired
    TacoRepository tacoRepository;
    @GetMapping()
    public Flux<Taco> recentTaco(){
        return tacoRepository.findAll().take(1);

    }
}
