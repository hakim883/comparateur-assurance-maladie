package ch.hakimdev.assurance.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.Objects;

/**
 * A fictional insurance company used for demo purposes only.
 * Names are intentionally invented and do not refer to any real Swiss insurer.
 */
@Entity
@Table(name = "insurers")
public class Insurer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    public Insurer() {
    }

    public Insurer(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Insurer insurer)) return false;
        return Objects.equals(id, insurer.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
