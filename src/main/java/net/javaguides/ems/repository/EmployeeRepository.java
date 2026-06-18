package net.javaguides.ems.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import net.javaguides.ems.entity.Employee;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public class EmployeeRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public List<Employee> findAll() {
        return entityManager
                .createQuery("FROM Employee", Employee.class)
                .getResultList();
    }

    public Optional<Employee> findById(Long id) {
        Employee employee = entityManager.find(Employee.class, id);
        return Optional.ofNullable(employee);
    }

    @Transactional
    public Employee save(Employee employee) {
        return entityManager.merge(employee);
    }

    @Transactional
    public void deleteById(Long id) {
        Employee employee = entityManager.find(Employee.class, id);
        if (employee != null) {
            entityManager.remove(employee);
        }
    }

    public boolean existsById(Long id) {
        Employee employee = entityManager.find(Employee.class, id);
        return employee != null;
    }
}