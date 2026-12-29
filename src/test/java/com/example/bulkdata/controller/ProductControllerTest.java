package com.example.bulkdata.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.example.bulkdata.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(ProductController.class)
class ProductControllerTest {
    @Autowired MockMvc mvc;
    @MockitoBean ProductService service;

    private void expectBadPost(String body) throws Exception {
        mvc.perform(post("/api/products/bulk").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isBadRequest());
        verifyNoInteractions(service);
    }

    @Test
    void validPostReturns201() throws Exception {
        mvc.perform(post("/api/products/bulk").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"products\":[{\"name\":\"Pen\",\"price\":10,\"quantity\":1}]}"))
                .andExpect(status().isCreated());
    }

    @Test
    void emptyListIsRejected() throws Exception {
        expectBadPost("{\"products\":[]}");
    }

    @Test
    void negativePriceIsRejected() throws Exception {
        expectBadPost("{\"products\":[{\"name\":\"Pen\",\"price\":-1,\"quantity\":1}]}");
    }

    @Test
    void brokenJsonIsRejected() throws Exception {
        expectBadPost("{oops");
    }

    @Test
    void getUsesDefaultPaging() throws Exception {
        mvc.perform(get("/api/products")).andExpect(status().isOk());
        verify(service).findAll(0, 100);
    }
}