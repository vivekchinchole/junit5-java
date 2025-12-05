package com.example.app.service;

import com.example.app.model.Employee;
import com.example.app.repo.EmployeeRepository;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.when;

import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;
    @InjectMocks
    private EmployeeService employeeService;

    private Employee emp;

    @BeforeEach
    void setUp() {
        emp = new Employee(1L, "Vivek", "vivek@test.com");
    }

    @Test
    void testCreateEmployee() {
        when(employeeRepository.save(any(Employee.class))).thenReturn(emp);

        Employee created = employeeService.createEmployee(emp);

        assertNotNull(created);
        assertEquals("Vivek", created.getName());
    }


    @Test
    void testGetEmployee() {
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(emp));

        Employee found = employeeService.getEmployee(1L);

        assertEquals("vivek@test.com", found.getEmail());
    }

    @Test
    void testUpdateEmployee() {
        Employee updatedDetails = new Employee(null, "New Name", "new@test.com");

        when(employeeRepository.findById(1L)).thenReturn(Optional.of(emp));
        when(employeeRepository.save(any(Employee.class))).thenReturn(emp);

        Employee updated = employeeService.updateEmployee(1L, updatedDetails);

        assertEquals("New Name", updated.getName());
    }

    // DELETE
    @Test
    void testDeleteEmployee() {
        doNothing().when(employeeRepository).deleteById(1L);

        employeeService.deleteEmployee(1L);

        verify(employeeRepository, times(1)).deleteById(1L);
    }

    // GET ALL
    @Test
    void testGetAll() {
        when(employeeRepository.findAll()).thenReturn(List.of(emp));

        List<Employee> list = employeeService.getAllEmployees();

        assertEquals(1, list.size());
    }
}

