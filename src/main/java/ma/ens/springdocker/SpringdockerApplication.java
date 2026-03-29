package ma.ens.springdocker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Annotation principale qui active la configuration automatique de Spring Boot
// et le scan des composants dans le package
@SpringBootApplication
public class SpringdockerApplication {

	// Point d'entrée de l'application Java
	public static void main(String[] args) {
		// Lance l'application Spring Boot et initialise tout le contexte
		SpringApplication.run(SpringdockerApplication.class, args);
	}

}