package com.stuart.fnol.controller;

import com.stuart.fnol.model.LossEntity;
import com.stuart.fnol.repository.LossRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
@SecurityRequirement(name = "oAuth")
public class LossController {

    private LossRepository lossRepository;

    @Operation(summary = "create a loss")
    @ApiResponse(
            responseCode = "200",
            description = "Success",
            content = @Content(schema = @Schema(implementation = LossEntity.class))
    )
    @PostMapping("/api/loss")
    public LossEntity addLoss(@Valid @RequestBody LossEntity lossEntity){
        return lossRepository.save(lossEntity);
    }

    @Operation(summary = "fetch a loss")
    @GetMapping("api/loss")
    public List<LossEntity> getAllLosses(){
        return lossRepository.findAll();
    }
}
