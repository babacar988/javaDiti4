package sn.javafx_diti4_2026.repository;



import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import sn.javafx_diti4_2026.Entity.Assurance;
import sn.javafx_diti4_2026.repository.interfaceRepo.IInterface;
import sn.javafx_diti4_2026.utils.JpaUtil;

import javax.persistence.EntityManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AssuranceRepository implements IInterface<Assurance> {

    private final EntityManager entityManager;

    public AssuranceRepository() {

        this.entityManager = JpaUtil.getEntityManagerFactory().createEntityManager();
    }


    @Override
    public void insert(Assurance assurance) {
        entityManager.getTransaction().begin();
        entityManager.persist(assurance);
        entityManager.getTransaction().commit();
    }

    @Override
    public void update(Assurance assurance) {
        entityManager.getTransaction().begin();
        entityManager.merge(assurance);
        entityManager.getTransaction().commit();
    }

    @Override
    public void delete(int id) {
        entityManager.getTransaction().begin();
        Assurance assurance = findById(id);
        entityManager.remove(assurance);
        entityManager.getTransaction().commit();
    }

    @Override
    public Assurance findById(int id) {
        return entityManager.find(Assurance.class, id);
    }

    @Override
    public ObservableList<Assurance> findAll() {
        List<Assurance> assurances;
        assurances = entityManager.createQuery("SELECT a FROM Assurance a", Assurance.class).getResultList();
        return FXCollections.observableArrayList(assurances);
    }
}
