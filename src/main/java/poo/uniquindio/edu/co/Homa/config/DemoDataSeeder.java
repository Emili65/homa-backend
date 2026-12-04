package poo.uniquindio.edu.co.Homa.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import poo.uniquindio.edu.co.Homa.model.entity.Alojamiento;
import poo.uniquindio.edu.co.Homa.model.entity.PerfilAnfitrion;
import poo.uniquindio.edu.co.Homa.model.entity.Resena;
import poo.uniquindio.edu.co.Homa.model.entity.Reserva;
import poo.uniquindio.edu.co.Homa.model.entity.Usuario;
import poo.uniquindio.edu.co.Homa.model.enums.EstadoAlojamiento;
import poo.uniquindio.edu.co.Homa.model.enums.EstadoReserva;
import poo.uniquindio.edu.co.Homa.model.enums.EstadoUsuario;
import poo.uniquindio.edu.co.Homa.model.enums.RolUsuario;
import poo.uniquindio.edu.co.Homa.model.enums.Servicio;
import poo.uniquindio.edu.co.Homa.repository.AlojamientoRepository;
import poo.uniquindio.edu.co.Homa.repository.PerfilAnfitrionRepository;
import poo.uniquindio.edu.co.Homa.repository.ResenaRepository;
import poo.uniquindio.edu.co.Homa.repository.ReservaRepository;
import poo.uniquindio.edu.co.Homa.repository.UsuarioRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Slf4j
@Component
@Order(2)
@RequiredArgsConstructor
public class DemoDataSeeder implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final AlojamientoRepository alojamientoRepository;
    private final PerfilAnfitrionRepository perfilAnfitrionRepository;
    private final ReservaRepository reservaRepository;
    private final ResenaRepository resenaRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${SEED_DEMO:false}")
    private boolean seedDemo;

    @Override
    public void run(String... args) {
        if (!seedDemo) {
            log.info("DemoDataSeeder: SEED_DEMO no esta activo, se omite la carga de datos de ejemplo.");
            return;
        }
        if (alojamientoRepository.count() > 0) {
            log.info("DemoDataSeeder: ya existen alojamientos, se omite la carga de datos de ejemplo.");
            return;
        }

        log.info("DemoDataSeeder: creando datos de demostracion...");

        Usuario anfitrion = crearUsuario(
                "Camila Rios", "anfitrion@homa.dev", "Homa2026Host!",
                RolUsuario.Anfitrion, true);
        anfitrion = usuarioRepository.save(anfitrion);

        PerfilAnfitrion perfil = PerfilAnfitrion.builder()
                .usuario(anfitrion)
                .sobreMi("Anfitriona desde 2021, amante de recibir viajeros de todo el mundo en Colombia.")
                .build();
        perfilAnfitrionRepository.save(perfil);

        Usuario huesped = crearUsuario(
                "Julian Torres", "huesped@homa.dev", "Homa2026Guest!",
                RolUsuario.Huesped, false);
        huesped = usuarioRepository.save(huesped);

        List<Alojamiento> alojamientos = List.of(
                crearAlojamiento(anfitrion, "Casa colonial en el centro de Cartagena",
                        "Hermosa casa colonial restaurada a dos cuadras de la Plaza Santo Domingo, con patio interior y terraza con vista a los tejados del centro amurallado.",
                        "Cartagena", "Calle de la Universidad #36-15", 10.4236, -75.5516,
                        650000.0, 6,
                        List.of(Servicio.WIFI, Servicio.AIRE_ACONDICIONADO, Servicio.COCINA, Servicio.TV, Servicio.ACCESO_PLAYA),
                        "https://images.unsplash.com/photo-1600585154340-be6161a56a0c?auto=format&fit=crop&w=1000&q=60",
                        "https://images.unsplash.com/photo-1600121848594-d8644e57abab?auto=format&fit=crop&w=1000&q=60"),
                crearAlojamiento(anfitrion, "Loft moderno en El Poblado, Medellin",
                        "Apartamento moderno con balcon, en el corazon de El Poblado, cerca de restaurantes y vida nocturna. Ideal para viajeros de negocios o turismo.",
                        "Medellin", "Carrera 35 #10-50", 6.2088, -75.5679,
                        320000.0, 3,
                        List.of(Servicio.WIFI, Servicio.GIMNASIO, Servicio.ZONA_TRABAJO, Servicio.LAVADORA, Servicio.BALCON),
                        "https://images.unsplash.com/photo-1600596542815-ffad4c1539a9?auto=format&fit=crop&w=1000&q=60",
                        "https://images.unsplash.com/photo-1600607687939-ce8a6c25118c?auto=format&fit=crop&w=1000&q=60"),
                crearAlojamiento(anfitrion, "Finca cafetera con vista a las montanas, Salento",
                        "Finca campestre rodeada de cafetales en el corazon del Eje Cafetero, con chimenea, jardin y vista panoramica al Valle de Cocora.",
                        "Salento", "Vereda Palestina, Km 3", 4.6378, -75.5692,
                        280000.0, 8,
                        List.of(Servicio.WIFI, Servicio.CHIMENEA, Servicio.JARDIN, Servicio.PARRILLA, Servicio.VISTA_MONTANA, Servicio.MASCOTAS_PERMITIDAS),
                        "https://images.unsplash.com/photo-1600210492486-724fe5c67fb0?auto=format&fit=crop&w=1000&q=60",
                        "https://images.unsplash.com/photo-1600047509807-ba8f99d2cdde?auto=format&fit=crop&w=1000&q=60"),
                crearAlojamiento(anfitrion, "Apartaestudio frente al mar en Santa Marta",
                        "Apartaestudio con vista directa al mar Caribe, a pasos de la playa y del centro historico de Santa Marta.",
                        "Santa Marta", "Carrera 1 #22-30", 11.2404, -74.1990,
                        210000.0, 2,
                        List.of(Servicio.WIFI, Servicio.AIRE_ACONDICIONADO, Servicio.VISTA_MAR, Servicio.ACCESO_PLAYA, Servicio.COCINA),
                        "https://images.unsplash.com/photo-1600566753086-00f18fb6b3ea?auto=format&fit=crop&w=1000&q=60",
                        "https://images.unsplash.com/photo-1512917774080-9991f1c4c750?auto=format&fit=crop&w=1000&q=60"),
                crearAlojamiento(anfitrion, "Casa campestre en Armenia, Quindio",
                        "Casa amplia con jardin y zona de BBQ, a 10 minutos del centro de Armenia, perfecta para familias o grupos grandes.",
                        "Armenia", "Vereda El Caimo, Km 5", 4.5339, -75.6811,
                        240000.0, 10,
                        List.of(Servicio.WIFI, Servicio.PISCINA, Servicio.PARRILLA, Servicio.ESTACIONAMIENTO, Servicio.JARDIN, Servicio.COCINA),
                        "https://images.unsplash.com/photo-1600585154526-990dced4db0d?auto=format&fit=crop&w=1000&q=60",
                        "https://images.unsplash.com/photo-1600566752355-35792bedcfea?auto=format&fit=crop&w=1000&q=60"),
                crearAlojamiento(anfitrion, "Cabana de montana en Guatape",
                        "Cabana de madera con vista al embalse de Guatape, ideal para desconectarse y disfrutar de la naturaleza antioqueña.",
                        "Guatape", "Vereda Santa Rita", 6.2322, -75.1590,
                        190000.0, 4,
                        List.of(Servicio.WIFI, Servicio.CHIMENEA, Servicio.VISTA_MONTANA, Servicio.PARRILLA, Servicio.CALEFACCION),
                        "https://images.unsplash.com/photo-1600047509358-9dc75507daeb?auto=format&fit=crop&w=1000&q=60",
                        "https://images.unsplash.com/photo-1601918774946-25832a4be0d6?auto=format&fit=crop&w=1000&q=60"));

        List<Alojamiento> guardados = alojamientoRepository.saveAll(alojamientos);

        reservaRepository.save(Reserva.builder()
                .alojamiento(guardados.get(0))
                .huesped(huesped)
                .cantidadHuespedes(2)
                .fechaEntrada(LocalDate.now().minusDays(20))
                .fechaSalida(LocalDate.now().minusDays(15))
                .precio(guardados.get(0).getPrecioPorNoche() * 5)
                .estado(EstadoReserva.COMPLETADA)
                .build());

        reservaRepository.save(Reserva.builder()
                .alojamiento(guardados.get(2))
                .huesped(huesped)
                .cantidadHuespedes(4)
                .fechaEntrada(LocalDate.now().plusDays(10))
                .fechaSalida(LocalDate.now().plusDays(13))
                .precio(guardados.get(2).getPrecioPorNoche() * 3)
                .estado(EstadoReserva.CONFIRMADA)
                .build());

        resenaRepository.save(Resena.builder()
                .alojamiento(guardados.get(0))
                .usuario(huesped)
                .calificacion(5)
                .comentario("Excelente ubicacion, la casa es espectacular y Camila muy atenta durante toda la estadia.")
                .esDestacado(true)
                .build());

        resenaRepository.save(Resena.builder()
                .alojamiento(guardados.get(2))
                .usuario(huesped)
                .calificacion(5)
                .comentario("La vista al Valle de Cocora es increible, ideal para desconectarse unos dias.")
                .esDestacado(true)
                .build());

        resenaRepository.save(Resena.builder()
                .alojamiento(guardados.get(3))
                .usuario(huesped)
                .calificacion(4)
                .comentario("Muy buena ubicacion frente al mar, el apartamento es pequeno pero comodo.")
                .esDestacado(false)
                .build());

        log.info("DemoDataSeeder: datos de demostracion creados (1 anfitrion, 1 huesped, {} alojamientos).",
                guardados.size());
    }

    private Usuario crearUsuario(String nombre, String email, String password, RolUsuario rol, boolean esAnfitrion) {
        return Usuario.builder()
                .nombre(nombre)
                .email(email)
                .contrasena(passwordEncoder.encode(password))
                .telefono("3000000001")
                .rol(rol)
                .estado(EstadoUsuario.ACTIVO)
                .esAnfitrion(esAnfitrion)
                .codigoActivacion(UUID.randomUUID().toString())
                .creadoEn(LocalDateTime.now())
                .build();
    }

    private Alojamiento crearAlojamiento(Usuario anfitrion, String titulo, String descripcion, String ciudad,
            String direccion, Double lat, Double lon, Double precio, Integer maxHuespedes,
            List<Servicio> servicios, String... imagenes) {
        return Alojamiento.builder()
                .titulo(titulo)
                .descripcion(descripcion)
                .ciudad(ciudad)
                .direccion(direccion)
                .latitud(lat)
                .longitud(lon)
                .precioPorNoche(precio)
                .maxHuespedes(maxHuespedes)
                .estado(EstadoAlojamiento.ACTIVO)
                .anfitrion(anfitrion)
                .servicios(servicios)
                .imagenes(List.of(imagenes))
                .build();
    }
}
