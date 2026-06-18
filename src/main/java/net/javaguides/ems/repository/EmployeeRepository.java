package net.javaguides.ems.repository;

import net.javaguides.ems.entity.Employee;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class EmployeeRepository {

    private final JdbcTemplate jdbcTemplate;

    public EmployeeRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // RowMapper: 把数据库一行数据 → 转成一个 Employee 对象
    private final RowMapper<Employee> employeeRowMapper = (rs, rowNum) -> {
        Employee emp = new Employee();
        emp.setId(rs.getLong("id"));
        emp.setFirstName(rs.getString("first_name"));
        emp.setLastName(rs.getString("last_name"));
        emp.setEmail(rs.getString("email_id"));
        return emp;
    };

    public List<Employee> findAll() {
        return jdbcTemplate.query("SELECT * FROM employee", employeeRowMapper);
    }

    public Optional<Employee> findById(Long id) {
        List<Employee> result = jdbcTemplate.query(
                "SELECT * FROM employee WHERE id = ?",
                employeeRowMapper,
                id
        );
        return result.isEmpty() ? Optional.empty() : Optional.of(result.get(0));
    }

    public Employee save(Employee emp) {
        if (emp.getId() == null) {
            KeyHolder keyHolder = new GeneratedKeyHolder();
            jdbcTemplate.update(con -> {
                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO employee(first_name, last_name, email_id) VALUES (?, ?, ?)",
                        Statement.RETURN_GENERATED_KEYS
                );
                ps.setString(1, emp.getFirstName());
                ps.setString(2, emp.getLastName());
                ps.setString(3, emp.getEmail());
                return ps;
            }, keyHolder);
            emp.setId(keyHolder.getKey().longValue());
        } else {
            jdbcTemplate.update(
                    "UPDATE employee SET first_name=?, last_name=?, email_id=? WHERE id=?",
                    emp.getFirstName(),
                    emp.getLastName(),
                    emp.getEmail(),
                    emp.getId()
            );
        }
        return emp;
    }

    public void deleteById(Long id) {
        jdbcTemplate.update("DELETE FROM employee WHERE id = ?", id);
    }

    public boolean existsById(Long id) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM employee WHERE id = ?",
                Integer.class,
                id
        );
        return count != null && count > 0;
    }
}