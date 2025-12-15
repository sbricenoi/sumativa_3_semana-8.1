package com.duoc.maquinaria.config;

import com.duoc.maquinaria.model.Maquinaria;
import com.duoc.maquinaria.model.Usuario;
import com.duoc.maquinaria.repository.MaquinariaRepository;
import com.duoc.maquinaria.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Inicializador de datos de prueba
 */
@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private MaquinariaRepository maquinariaRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Verificar si ya existen usuarios
        if (usuarioRepository.count() == 0) {
            // Crear usuarios de prueba
            Usuario admin = new Usuario();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRol(Usuario.Rol.ADMIN);
            admin.setNombre("Administrador del Sistema");
            admin.setEmail("admin@maquinaria.com");
            usuarioRepository.save(admin);

            Usuario owner = new Usuario();
            owner.setUsername("propietario");
            owner.setPassword(passwordEncoder.encode("owner123"));
            owner.setRol(Usuario.Rol.OWNER);
            owner.setNombre("Juan Propietario");
            owner.setEmail("propietario@maquinaria.com");
            usuarioRepository.save(owner);

            Usuario user = new Usuario();
            user.setUsername("usuario");
            user.setPassword(passwordEncoder.encode("user123"));
            user.setRol(Usuario.Rol.USER);
            user.setNombre("María Usuario");
            user.setEmail("usuario@maquinaria.com");
            usuarioRepository.save(user);

            // Crear maquinarias de prueba
            Maquinaria tractor1 = new Maquinaria();
            tractor1.setNombre("Tractor John Deere 6155R");
            tractor1.setDescripcion("Tractor de alta potencia para tareas agrícolas pesadas");
            tractor1.setEstado(Maquinaria.Estado.DISPONIBLE);
            tractor1.setPropietario(owner);
            tractor1.setPrecioDiario(150000.0);
            tractor1.setCategoria("Tractores");
            maquinariaRepository.save(tractor1);

            Maquinaria cosechadora = new Maquinaria();
            cosechadora.setNombre("Cosechadora New Holland CR8.90");
            cosechadora.setDescripcion("Cosechadora de alto rendimiento para cereales");
            cosechadora.setEstado(Maquinaria.Estado.DISPONIBLE);
            cosechadora.setPropietario(owner);
            cosechadora.setPrecioDiario(250000.0);
            cosechadora.setCategoria("Cosechadoras");
            maquinariaRepository.save(cosechadora);

            Maquinaria fumigadora = new Maquinaria();
            fumigadora.setNombre("Fumigadora Jacto Columbia AD18");
            fumigadora.setDescripcion("Fumigadora autopropulsada con alta capacidad");
            fumigadora.setEstado(Maquinaria.Estado.DISPONIBLE);
            fumigadora.setPropietario(admin);
            fumigadora.setPrecioDiario(80000.0);
            fumigadora.setCategoria("Fumigadoras");
            maquinariaRepository.save(fumigadora);

            Maquinaria sembradora = new Maquinaria();
            sembradora.setNombre("Sembradora Semeato PSE 8");
            sembradora.setDescripcion("Sembradora de precisión para siembra directa");
            sembradora.setEstado(Maquinaria.Estado.DISPONIBLE);
            sembradora.setPropietario(owner);
            sembradora.setPrecioDiario(60000.0);
            sembradora.setCategoria("Sembradoras");
            maquinariaRepository.save(sembradora);

            Maquinaria rastra = new Maquinaria();
            rastra.setNombre("Rastra de Discos 32\"");
            rastra.setDescripcion("Rastra pesada para preparación de terreno");
            rastra.setEstado(Maquinaria.Estado.MANTENIMIENTO);
            rastra.setPropietario(owner);
            rastra.setPrecioDiario(40000.0);
            rastra.setCategoria("Implementos");
            maquinariaRepository.save(rastra);

            System.out.println("✅ Datos iniciales creados exitosamente");
            System.out.println("👤 Usuario admin - Password: admin123");
            System.out.println("👤 Usuario propietario - Password: owner123");
            System.out.println("👤 Usuario usuario - Password: user123");
        }
    }
}

