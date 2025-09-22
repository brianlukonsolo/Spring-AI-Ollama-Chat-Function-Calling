package com.brianlukonsolo.Controller;

import com.brianlukonsolo.services.OllamaService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class FunctionCallingController {

    private final OllamaService service;

    public FunctionCallingController(OllamaService service) {
        this.service = service;
    }

    // Request DTO
    public record StockPriceRequest(
            @NotBlank(message = "company must not be blank")
            String company
    ) {}

    // Response DTO
    public record StockPriceResponse(String company, String answer) {}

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
