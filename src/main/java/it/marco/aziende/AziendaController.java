package it.marco.aziende;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/aziende")
public class AziendaController {

    private final List<Azienda> aziende = List.of(
        new Azienda("NTT Data", "Cosenza", List.of("Angular", "Java", "Spring Boot"), "https://it.nttdata.com"),
        new Azienda("Lutech", "Rende", List.of("AI", "GenAI", "Data"), "https://lutech.group/it/careers"),
        new Azienda("Innovaway", "Cosenza", List.of("Angular", "IT Service Management"), "https://www.innovaway.it"),
        new Azienda("IET", "Rende", List.of("AI", "Big Data", "Cloud", "DevOps"), "https://careers.iet.it"),
        new Azienda("Internet & Idee", "Cosenza", List.of("QA", "Security", "Web", "Mobile"), "https://www.internet-idee.net/it/professionisti-candidatura.php")
    );

    @GetMapping
    public List<Azienda> lista(
            @RequestParam(required = false) String citta,
            @RequestParam(required = false) String tecnologia) {
        return aziende.stream()
            .filter(a -> citta == null || a.citta().equalsIgnoreCase(citta))
            .filter(a -> tecnologia == null || a.tecnologie().stream().anyMatch(t -> t.equalsIgnoreCase(tecnologia)))
            .toList();
    }
}
