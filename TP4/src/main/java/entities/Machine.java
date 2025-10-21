package entities;

import java.util.Date;
import javax.persistence.*;

@Entity
@NamedNativeQuery(name = "findBetweenDateNative", query = "select * from machine where dateAchat between :d1 and :d2", resultClass = Machine.class)
@NamedQuery(name = "findBetweenDate", query = "from Machine where dateAchat between :d1 and :d2")
public class Machine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String ref;

    @Temporal(TemporalType.DATE)
    private Date dateAchat;

    @ManyToOne
    private Salle salle;

    public Machine(String reference, Date purchaseDate, Salle room) {
        this.ref = reference;
        this.dateAchat = purchaseDate;
        this.salle = room;
    }

    public Machine() {

    }

    public String getRef() {
        return ref;
    }

    public Date getDateAchat() {
        return dateAchat;
    }

    public void setRef(String reference) {
        this.ref = reference;
    }

    public void setDateAchat(Date purchaseDate) {
        this.dateAchat = purchaseDate;
    }

    public void setSalle(Salle room) {
        this.salle = room;
    }

    public Salle getSalle() {
        return salle;
    }

    public int getId() {
        return id;
    }
}