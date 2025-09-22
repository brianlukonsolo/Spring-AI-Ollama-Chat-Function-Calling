package com.brianlukonsolo.Controller;

import com.brianlukonsolo.dto.StockPriceRequest;
import com.brianlukonsolo.dto.StockPriceResponse;
import com.brianlukonsolo.services.OllamaService;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class FunctionCallingController {

    private final OllamaService service;

    public FunctionCallingController(OllamaService service) {
        this.service = service;
    }

    @PostMapping(
            value = "/function-calling",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public StockPriceResponse getStockPrice(@Valid @RequestBody StockPriceRequest req) {
        String answer = service.getStockPrice(req.company());
        return new StockPriceResponse(req.company(), answer);
    }
}
