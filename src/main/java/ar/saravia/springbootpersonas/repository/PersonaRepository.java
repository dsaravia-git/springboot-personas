package ar.saravia.springbootpersonas.repository;

import ar.saravia.springbootpersonas.entity.Persona;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonaRepository
        extends JpaRepository<Persona, Integer> {

}
