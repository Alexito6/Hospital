import jakarta.persistence.*;

import java.util.Set;

@Entity
public class Paciente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_paciente", nullable = false)
    private Long id;

    @Column(name = "nombre_paciente", nullable = false)
    private String nombre;

    @Column(name = "telefono")
    private String telefono;

    @OneToOne(mappedBy = "paciente", cascade = CascadeType.ALL)
    private ExpedienteMedico expedienteMedico;

    @ManyToMany
    @JoinTable(
            name = "alergias_pacientes",
            joinColumns = @JoinColumn(name = "id_paciente"),
            inverseJoinColumns = @JoinColumn(name = "id_alergia")
    )
    private Set<Alergia> alergias;
}

