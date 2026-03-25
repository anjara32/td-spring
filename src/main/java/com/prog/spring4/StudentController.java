import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentValidator studentValidator;

    // Injection de dépendance par constructeur
    public StudentController(StudentValidator studentValidator) {
        this.studentValidator = studentValidator;
    }

    @PostMapping
    public ResponseEntity<String> createStudents(@RequestBody List<Student> students) {
        for (Student student : students) {
            // On délègue la responsabilité de validation
            if (!studentValidator.isValid(student)) {
                return ResponseEntity.badRequest()
                        .body("Erreur : La référence, le prénom et le nom sont obligatoires.");
            }
        }

        // Si tout est valide, on imagine ici l'appel à un service de sauvegarde
        return ResponseEntity.ok("Liste d'étudiants créée avec succès !");
    }
}