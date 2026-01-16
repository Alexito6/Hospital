import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class ExpedienteMedico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_expediente", nullable = false)
    private Long id;

    @Column(name = "fecha_alta")
    private LocalDate fechaAlta;

    @Enumerated(EnumType.STRING) // mejor que ORDINAL
    @Column(name = "grupo_sanguineo")
    private GrupoSanguineo grupoSanguineo;

    @OneToOne
    @JoinColumn(name = "id_paciente", nullable = false)
    private Paciente paciente;
}

