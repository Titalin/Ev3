package com.ejemplo.msb.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "programa_division")
public class EntityBEntityA {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "programa_id", nullable = false)
    private EntityB entityB;
    @Column(name = "division_id", nullable = false)
    private Long entityAId;

    public EntityBEntityA() {
    }

    public EntityBEntityA(EntityB b, Long a) {
        entityB = b;
        entityAId = a;
    }

    public Long getId() {
        return id;
    }

    public EntityB getEntityB() {
        return entityB;
    }

    public void setEntityB(EntityB b) {
        entityB = b;
    }

    public Long getEntityAId() {
        return entityAId;
    }

    public void setEntityAId(Long id) {
        entityAId = id;
    }
}
