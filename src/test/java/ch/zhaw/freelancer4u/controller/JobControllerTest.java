package ch.zhaw.freelancer4u.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import ch.zhaw.freelancer4u.repository.CompanyRepository;
import ch.zhaw.freelancer4u.security.TestSecurityConfig;

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestSecurityConfig.class)
@TestMethodOrder(OrderAnnotation.class)
public class JobControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CompanyRepository companyRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private static String jobId;

    private String getCompanyId() {
        return companyRepository.findAll().get(0).getId();
    }

    @Test
    @Order(1)
    public void createJobTest() throws Exception {
        String jsonBody = """
            {
              "title": "Test Job",
              "description": "Test Description",
              "jobType": "IMPLEMENT",
              "earnings": 150.0,
              "companyId": "%s"
            }
            """.formatted(getCompanyId());

        MvcResult result = mockMvc.perform(post("/api/job")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonBody))
                .andExpect(status().isCreated())
                .andReturn();

        String response = result.getResponse().getContentAsString();
        JsonNode jsonNode = objectMapper.readTree(response);
        jobId = jsonNode.get("id").asText();
    }

    @Test
    @Order(2)
    public void getJobByIdTest() throws Exception {
        mockMvc.perform(get("/api/job/" + jobId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Test Job"))
                .andExpect(jsonPath("$.description").value("Test Description"))
                .andExpect(jsonPath("$.companyId").value(getCompanyId()));
    }

    @Test
    @Order(3)
    public void deleteJobByIdTest() throws Exception {
        mockMvc.perform(delete("/api/job/" + jobId))
                .andExpect(status().isOk());
    }

    @Test
    @Order(4)
    public void getDeletedJobTest() throws Exception {
        mockMvc.perform(get("/api/job/" + jobId))
                .andExpect(status().isNotFound());
    }
}