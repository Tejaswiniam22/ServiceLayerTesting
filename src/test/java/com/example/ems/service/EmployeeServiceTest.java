package com.example.ems.service;

import com.example.ems.model.Employee;
import com.example.ems.repository.EmployeeRepository;
import com.example.ems.service.impl.EmployeeServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    @Test
    void createEmployee_validInput_success() {
        Employee input = new Employee(null, "John Doe", "IT", 5000.0);

        when(employeeRepository.save(any(Employee.class))).thenAnswer(invocation -> {
            Employee e = invocation.getArgument(0);
            e.setId(1L);
            return e;
        });

        Employee saved = employeeService.createEmployee(input);

        verify(employeeRepository).save(input);
        assertNotNull(saved.getId());
        assertEquals("John Doe", saved.getName());
        assertEquals("IT", saved.getDepartment());
        assertEquals(5000.0, saved.getSalary());
    }

    @Test
    void createEmployee_nullName_throwsException() {
        Employee input = new Employee(null, null, "HR", 4000.0);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> employeeService.createEmployee(input));
        assertEquals("Employee name must not be null", ex.getMessage());
        verify(employeeRepository, never()).save(any());
    }

    @Test
    void getEmployeeById_validId_success() {
        Employee e = new Employee(1L, "Alice", "Finance", 7000.0);
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(e));

        Employee res = employeeService.getEmployeeById(1L);

        assertEquals(e, res);
        verify(employeeRepository).findById(1L);
    }

    @Test
    void getEmployeeById_invalidId_throwsException() {
        when(employeeRepository.findById(2L)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class, () -> employeeService.getEmployeeById(2L));
        verify(employeeRepository).findById(2L);
    }

    @Test
    void updateEmployee_validId_success() {
        Employee existing = new Employee(1L, "Bob", "Sales", 3000.0);
        Employee updated = new Employee(null, "Bobby", "Sales", 3500.0);

        when(employeeRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(employeeRepository.save(any(Employee.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Employee res = employeeService.updateEmployee(1L, updated);

        verify(employeeRepository).findById(1L);
        verify(employeeRepository).save(existing);
        assertEquals("Bobby", res.getName());
        assertEquals(3500.0, res.getSalary());
    }

    @Test
    void updateEmployee_invalidId_throwsException() {
        when(employeeRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class, () -> employeeService.updateEmployee(99L, new Employee(null, "X", "Y", 1000.0)));
        verify(employeeRepository).findById(99L);
        verify(employeeRepository, never()).save(any());
    }

    @Test
    void deleteEmployee_validId_success() {
        Employee e = new Employee(1L, "Carl", "Ops", 2500.0);
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(e));

        employeeService.deleteEmployee(1L);

        verify(employeeRepository).deleteById(1L);
    }

    @Test
    void deleteEmployee_invalidId_throwsException() {
        when(employeeRepository.findById(2L)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class, () -> employeeService.deleteEmployee(2L));
        verify(employeeRepository).findById(2L);
        verify(employeeRepository, never()).deleteById(anyLong());
    }
}
