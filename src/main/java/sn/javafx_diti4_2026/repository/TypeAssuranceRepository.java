package sn.javafx_diti4_2026.repository;

import javax.persistence.EntityManager;
import sn.javafx_diti4_2026.Entity.TypeAssurance;
import sn.javafx_diti4_2026.repository.interfaceRepo.IInterface;
import sn.javafx_diti4_2026.utils.JpaUtil;


import java.util.List;

public class TypeAssuranceRepository implements IInterface<TypeAssurance> {

    private final EntityManager entityManager;

    public TypeAssuranceRepository() {
        this.entityManager = JpaUtil.getEntityManagerFactory().createEntityManager();
    }

    @Override
    public void insert(TypeAssurance typeAssurance) {
            entityManager.getTransaction().begin();
            entityManager.persist(typeAssurance);
            entityManager.getTransaction().commit();
    }

    @Override
    public void update(TypeAssurance typeAssurance) {
            entityManager.getTransaction().begin();
            entityManager.merge(typeAssurance);
            entityManager.getTransaction().commit();
    }

    @Override
    public void delete(int id) {
                entityManager.getTransaction().begin();
                TypeAssurance typeAssurance = findById(id);
                entityManager.remove(typeAssurance);
    }


    @Override
    public TypeAssurance findById(int id) {

        return entityManager.find(TypeAssurance.class, id);
    }

    @Override
    public List<TypeAssurance> findAll() {
        return entityManager.createQuery("SELECT t FROM TypeAssurance t", TypeAssurance.class)
                .getResultList();
    }
}