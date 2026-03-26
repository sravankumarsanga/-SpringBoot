package com.app.entity;


import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class EmployeeDaoImpl implements EmployeeDao {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void save(Employee emp) {
        entityManager.persist(emp);
    }

    @Override
    public Employee getById(int id) {
        return entityManager.find(Employee.class, id);
    }

    @Override
    public List<Employee> getAll() {
        return entityManager
                .createQuery("FROM Employee", Employee.class)
                .getResultList();
    }

    @Override
    public void update(Employee emp) {
        entityManager.merge(emp);
    }

    @Override
    public void delete(int id) {
        Employee emp = getById(id);
        if (emp != null) {
            entityManager.remove(emp);
        }
    }
}
