package dev.velasquez.sprintbootreactor;

import dev.velasquez.sprintbootreactor.model.Usuario;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import reactor.core.publisher.Flux;

import java.util.UUID;

@SpringBootApplication
@Slf4j
public class SprintBootReactorApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(SprintBootReactorApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Flux<Usuario> nombres = Flux.just("Samuel Velasquez", "Matias Velasquez", "Eliana Cuadros", "Hernán Velasquez", "Bruce Lee", "Bruce Willis")
                .map(name -> new Usuario(name.split(" ")[0].toLowerCase(), name.split(" ")[1].toLowerCase(), UUID.randomUUID().toString().substring(24)))
                .filter(usuario -> !usuario.getName().equalsIgnoreCase("bruce"))
                .doOnNext(user -> {
                    if (user == null) {
                        throw new RuntimeException("El usuario no puede ser nulo");
                    }
                });
                nombres.map(usuario -> {
                    String name = usuario.getName().concat(" ").concat(usuario.getLastName());
                    return name;
                });


        nombres.subscribe(i -> log.info(i.toString()),
                error -> log.error(error.getMessage()),
                new Runnable() {
                    @Override
                    public void run() {
                        log.info("Ha finalizado la ejecución del observable Flux");
                    }
                }
        );

    }
}
