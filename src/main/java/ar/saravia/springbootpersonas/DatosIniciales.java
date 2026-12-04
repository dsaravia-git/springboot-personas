package ar.saravia.springbootpersonas;

import ar.saravia.springbootpersonas.entity.Persona;
import ar.saravia.springbootpersonas.repository.PersonaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DatosIniciales implements CommandLineRunner {

    private final PersonaRepository personaRepository;

    public DatosIniciales(PersonaRepository personaRepository) {
        this.personaRepository = personaRepository;
    }

    @Override
    public void run(String... args) {

        personaRepository.deleteById(35);
        System.out.println("Persona Borrada");

    }
}
