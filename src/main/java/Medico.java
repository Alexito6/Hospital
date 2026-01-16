import jakarta.persistence.*;

@Entity
public class Medico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_medico", nullable = false)
    private Long id;

    @Column(name = "especialidad", nullable = false)
    String especialidad;

    @Enumerated(EnumType.STRING) // mejor que ORDINAL
    @Column(name = "estado")
    private Estado estado;

    @OneToMany(mappedBy = "citas")
}
