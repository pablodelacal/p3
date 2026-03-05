//package edu.comillas.icai.gitt.pat.spring.p3;


//Maven no me funciona bien, falta arreglarlo para prácticas posteriores
//pero la estructura seria esta




//import edu.comillas.icai.gitt.pat.spring.p3.repository.CarritoRepository;
//import org.junit.jupiter.api.Assertions;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.http.MediaType;
//import org.springframework.security.test.context.support.WithMockUser;
//import org.springframework.test.web.servlet.MockMvc;
//
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//@SpringBootTest // Levanta la app entera para el test [cite: 133]
//@AutoConfigureMockMvc // Para usar MockMvc y simular peticiones HTTP
//class TestCarritoIntegracion {
//
//    @Autowired MockMvc mvc;
//    @Autowired CarritoRepository repoCarrito;
//
//    @Test
//    @WithMockUser // Pongo esto pq la seguridad pide estar autenticado [cite: 87, 89]
//    void crearCarrito_devuelve201_ySeGuarda() throws Exception {
//        // Guardo cuantos hay antes de lanzar el post
//        long antes = repoCarrito.count();
//
//        // El JSON con los campos de mi entidad Carrito
//        String body = """
//        {
//          "idCarrito": "C1",
//          "idUsuario": "U1",
//          "correoUsuario": "user@test.com",
//          "totalPrecio": 0.0
//        }
//        """;
//
//        // Simulo el POST al endpoint
//        mvc.perform(post("/api/carrito")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(body))
//                .andExpect(status().isCreated()); // Espero el 201 [cite: 37]
//
//        // Compruebo que se ha sumado uno en la BBDD
//        Assertions.assertEquals(antes + 1, repoCarrito.count());
//    }
//}