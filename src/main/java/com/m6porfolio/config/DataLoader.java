package com.m6porfolio.config;

import com.m6porfolio.model.*;
import com.m6porfolio.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private EmpleadoRepository empleadoRepository;

    @Autowired
    private InstructorRepository instructorRepository;

    @Autowired
    private CursoRepository cursoRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (usuarioRepository.count() == 0) {
            // Crear usuario admin
            Usuario admin = new Usuario();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRol(Rol.ADMIN);
            usuarioRepository.save(admin);

            // Crear usuario empleado
            Usuario usuarioEmpleado = new Usuario();
            usuarioEmpleado.setUsername("empleado");
            usuarioEmpleado.setPassword(passwordEncoder.encode("empleado123"));
            usuarioEmpleado.setRol(Rol.EMPLEADO);
            usuarioRepository.save(usuarioEmpleado);

            // Crear empleado vinculado al usuario
            Empleado empleado = new Empleado();
            empleado.setNombre("Juan Pérez");
            empleado.setEmail("juan.perez@empresa.com");
            empleado.setUsuario(usuarioEmpleado);
            empleadoRepository.save(empleado);

            // Crear instructores
            Instructor instructor1 = new Instructor();
            instructor1.setNombre("María García");
            instructor1.setEmail("maria.garcia@empresa.com");
            instructorRepository.save(instructor1);

            Instructor instructor2 = new Instructor();
            instructor2.setNombre("Carlos López");
            instructor2.setEmail("carlos.lopez@empresa.com");
            instructorRepository.save(instructor2);

            // Crear cursos
            Curso curso1 = new Curso();
            curso1.setNombre("Introducción a Java");
            curso1.setDescripcion("Aprende los fundamentos de Java desde cero");
            curso1.setFechaInicio(LocalDate.now().plusDays(7));
            curso1.setFechaFin(LocalDate.now().plusDays(37));
            curso1.setInstructor(instructor1);
            cursoRepository.save(curso1);

            Curso curso2 = new Curso();
            curso2.setNombre("Spring Boot Avanzado");
            curso2.setDescripcion("Domina Spring Boot y crea aplicaciones empresariales");
            curso2.setFechaInicio(LocalDate.now().plusDays(14));
            curso2.setFechaFin(LocalDate.now().plusDays(44));
            curso2.setInstructor(instructor2);
            cursoRepository.save(curso2);

            Curso curso3 = new Curso();
            curso3.setNombre("Seguridad en Aplicaciones Web");
            curso3.setDescripcion("Implementa seguridad robusta con Spring Security");
            curso3.setFechaInicio(LocalDate.now().plusDays(21));
            curso3.setFechaFin(LocalDate.now().plusDays(51));
            curso3.setInstructor(instructor1);
            cursoRepository.save(curso3);

            System.out.println("===========================================");
            System.out.println("Datos de prueba creados exitosamente:");
            System.out.println("- Admin: admin/admin123");
            System.out.println("- Empleado: empleado/empleado123");
            System.out.println("- 3 cursos disponibles");
            System.out.println("===========================================");
        }
    }
}
