package entities;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "salles")
public class Salle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String code;

    @OneToMany(mappedBy = "salle", fetch = FetchType.EAGER)
    private List<Machine> machines;

    public Salle(String roomCode) {
        this.code = roomCode;
    }

    public Salle() {

    }

    public String getCode() {
        return code;
    }

    public List<Machine> getMachines() {
        return machines;
    }

    public void setCode(String roomCode) {
        this.code = roomCode;
    }

    public int getId() {
        return id;
    }
}