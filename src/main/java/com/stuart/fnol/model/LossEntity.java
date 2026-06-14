package com.stuart.fnol.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Loss")
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "loss")
@Getter
public class LossEntity {
    @Id
    @GeneratedValue
    @Schema
    private String lossId;

    @NotNull
    private String lossDate;
}
