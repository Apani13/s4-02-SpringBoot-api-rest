package cat.itacademy.s04.s02.n01.fruit;

import cat.itacademy.s04.s02.n01.fruit.dto.FruitRequestDTO;
import cat.itacademy.s04.s02.n01.fruit.repository.FruitRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.notNullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@SpringBootTest
@AutoConfigureMockMvc
class FruitControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private FruitRepository fruitRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void resetDatabase() {
        fruitRepository.deleteAll();
    }


    private String toJson(Object o) throws Exception {
        return objectMapper.writeValueAsString(o);
    }

    private long createFruitAndReturnId(String name, int weight) throws Exception {
        String json = mockMvc.perform(post("/fruits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(toJson(new FruitRequestDTO(name, weight))))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        JsonNode node = objectMapper.readTree(json);
        return node.get("id").asLong();
    }



    @Test
    void givenValidBody_whenPostFruit_then201AndBody() throws Exception {
        // Arrange
        FruitRequestDTO dto = new FruitRequestDTO("melocotón", 10);

        // Act + Assert
        mockMvc.perform(post("/fruits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(toJson(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", notNullValue()))
                .andExpect(jsonPath("$.name").value("melocotón"))
                .andExpect(jsonPath("$.weightInKilos").value(10));
    }

    @Test
    void givenInvalidBody_whenPostFruit_then400() throws Exception {

        FruitRequestDTO dto = new FruitRequestDTO("", -1);


        mockMvc.perform(post("/fruits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(toJson(dto)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void givenNoFruits_whenGetAll_then200AndEmptyArray() throws Exception {

        mockMvc.perform(get("/fruits"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    @Test
    void givenExistingId_whenGetById_then200AndBody() throws Exception {

        long id = createFruitAndReturnId("Ciruelita", 4);


        mockMvc.perform(get("/fruits/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.name").value("Ciruelita"))
                .andExpect(jsonPath("$.weightInKilos").value(4));
    }

    @Test
    void givenNonExistingId_whenGetById_then404() throws Exception {

        mockMvc.perform(get("/fruits/{id}", 676767))
                .andExpect(status().isNotFound());
    }

    @Test
    void givenExistingIdAndValidBody_whenPutFruit_then200AndUpdatedBody() throws Exception {

        long id = createFruitAndReturnId("Pera", 4);
        FruitRequestDTO update = new FruitRequestDTO("Pera de san Juan", 8);


        mockMvc.perform(put("/fruits/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(toJson(update)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.name").value("Pera de san Juan"))
                .andExpect(jsonPath("$.weightInKilos").value(8));
    }

    @Test
    void givenNonExistingId_whenPutFruit_then404() throws Exception {

        FruitRequestDTO update = new FruitRequestDTO("Lichito", 1);


        mockMvc.perform(put("/fruits/{id}", 64645)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(toJson(update)))
                .andExpect(status().isNotFound());
    }

    @Test
    void givenExistingIdAndInvalidBody_whenPutFruit_then400() throws Exception {

        long id = createFruitAndReturnId("kiwito", 6);
        FruitRequestDTO invalid = new FruitRequestDTO("", -5);


        mockMvc.perform(put("/fruits/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(toJson(invalid)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void givenExistingId_whenDeleteFruit_then204() throws Exception {

        long id = createFruitAndReturnId("Platanito", 2);


        mockMvc.perform(delete("/fruits/{id}", id))
                .andExpect(status().isNoContent());
    }

    @Test
    void givenNonExistingId_whenDeleteFruit_then404() throws Exception {

        mockMvc.perform(delete("/fruits/{id}", 3453425))
                .andExpect(status().isNotFound());
    }
}
