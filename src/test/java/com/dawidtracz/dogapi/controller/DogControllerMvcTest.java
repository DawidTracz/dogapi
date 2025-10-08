package com.dawidtracz.dogapi.controller;

import com.dawidtracz.dogapi.dto.DogCreateUpdateDto;
import com.dawidtracz.dogapi.dto.DogDto;
import com.dawidtracz.dogapi.dto.DogFilter;
import com.dawidtracz.dogapi.service.DogService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = DogController.class)
class DogControllerMvcTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private DogService dogService;

    @Test
    void createDog_returnsCreated() throws Exception {
        // given
        DogCreateUpdateDto request = DogCreateUpdateDto.builder()
                .name("Rex")
                .breed("German Shepherd")
                .build();

        DogDto response = DogDto.builder()
                .id("123")
                .name("Rex")
                .breed("German Shepherd")
                .build();

        Mockito.when(dogService.createDog(any(DogCreateUpdateDto.class))).thenReturn(response);

        // when/then
        mockMvc.perform(post("/dogs")
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value("123"))
                .andExpect(jsonPath("$.name").value("Rex"))
                .andExpect(jsonPath("$.breed").value("German Shepherd"));
    }

    @Test
    void getDogs_returnsDog() throws Exception {
        // given
        DogDto dog = DogDto.builder()
                .id("123")
                .name("Rex")
                .breed("German Shepherd")
                .build();
        Page<DogDto> page = new PageImpl<>(List.of(dog));

        Mockito.when(dogService.getDogs(any(DogFilter.class), any(Pageable.class))).thenReturn(page);

        // when/then
        mockMvc.perform(get("/dogs")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].id").value("123"))
                .andExpect(jsonPath("$.content[0].name").value("Rex"));
    }

    @Test
    void getDog_returnsDog() throws Exception {
        // given
        DogDto dog = DogDto.builder()
                .id("123")
                .name("Rex")
                .breed("German Shepherd")
                .build();

        Mockito.when(dogService.getDog("123")).thenReturn(dog);

        // when/then
        mockMvc.perform(get("/dogs/{id}", "123")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("123"))
                .andExpect(jsonPath("$.name").value("Rex"));
    }

    @Test
    void updateDog_returnsUpdated() throws Exception {
        // given
        DogCreateUpdateDto request = DogCreateUpdateDto.builder()
                .name("Rex Updated")
                .breed("German Shepherd")
                .build();

        DogDto updated = DogDto.builder()
                .id("123")
                .name("Rex Updated")
                .breed("German Shepherd")
                .build();

        Mockito.when(dogService.updateDog(eq("123"), any(DogCreateUpdateDto.class))).thenReturn(updated);

        // when/then
        mockMvc.perform(put("/dogs/{id}", "123")
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("123"))
                .andExpect(jsonPath("$.name").value("Rex Updated"));
    }

    @Test
    void deleteDog_returnsNoContent() throws Exception {
        // given
        Mockito.doNothing().when(dogService).markAsDeleted("123");

        // when/then
        mockMvc.perform(delete("/dogs/{id}", "123"))
                .andExpect(status().isNoContent());
        Mockito.verify(dogService).markAsDeleted("123");
    }
}