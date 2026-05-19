package modelos;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "estudiante")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Estudiante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_estudiante")
    private Long id;

    @Column(length = 100, nullable = false, name = "nombre_estudiante")
    private String nombre;

    @Column(length = 100, nullable = false, unique = true, name = "email_estudiante")
    private String email;

    @Column(length = 20, name = "carne_estudiante")
    private String carnet;

    @Column(name = "semestre")
    private int semestre;

    @ManyToOne
    @JoinColumn(name = "id_ciudad", nullable = false)
    private Ciudad ciudad;
}
