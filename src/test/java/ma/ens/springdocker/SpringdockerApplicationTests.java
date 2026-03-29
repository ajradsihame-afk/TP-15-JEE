package ma.ens.springdocker;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

// Annotation qui indique que ce test va démarrer le contexte Spring Boot complet
@SpringBootTest
class SpringdockerApplicationTests {

	// Méthode de test basique pour vérifier que l'application démarre correctement
	@Test
	void contextLoads() {
		// Aucun contenu : si le contexte Spring se charge sans erreur, le test est validé
	}

}