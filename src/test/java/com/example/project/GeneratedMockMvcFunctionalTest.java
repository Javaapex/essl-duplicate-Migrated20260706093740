import com.example.project.model.User;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.time.LocalDate;
import java.util.Random;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class GeneratedMockMvcFunctionalTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private String email;
    private User user;

    @BeforeEach
    void setUp() {
        email = "functional_test_" + System.currentTimeMillis() + "@example.com";
        user = new User(
                null,
                "John",
                "Doe",
                email,
                LocalDate.of(1990, 1, 1),
                "password123",
                "1234567890",
                "123 Main St"
        );
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void testGetAllUsers() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/api/v1/user/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    @Test
    void testGetUser() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/api/v1/user/get")
                        .param("email", email)
                        .param("password", "wrong_password"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void testGetProfile() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/api/v1/user/profile")
                        .param("email", email))
                .andExpect(status().isNotFound());
    }

    @Test
    void testAddUser() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.post("/api/v1/user/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("User registered successfully"));
    }

    @Test
    void testAddExistingUser() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.post("/api/v1/user/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("User registered successfully"));

        mockMvc.perform(MockMvcRequestBuilders.post("/api/v1/user/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isConflict());
    }

    @Test
    void testUpdateUser() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.post("/api/v1/user/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("User registered successfully"));

        User updatedUser = new User(
                null,
                "Jane",
                "Doe",
                email,
                LocalDate.of(1990, 1, 1),
                "password123",
                "1234567890",
                "123 Main St"
        );

        mockMvc.perform(MockMvcRequestBuilders.put("/api/v1/user/update")
                        .param("email", email)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedUser)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("User updated successfully"));
    }

    @Test
    void testDeleteUser() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.post("/api/v1/user/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("User registered successfully"));

        mockMvc.perform(MockMvcRequestBuilders.delete("/api/v1/user/delete")
                        .param("email", email))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("User deleted successfully"));
    }
}