package dev.gabmeula.passswordgeneratorapi.generator;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record PasswordGeneratorConfig(

     @NotNull(message = "Password length is required")
     @Min(value = 8, message = "Password must be at least 8 characters long")
     @Max(value = 255, message = "Password cannot exceed 255 characters")
     int lenght,
     
     @NotNull(message = "Please specify whether to include uppercase letters")
     boolean includeUpper,

     @NotNull(message = "Please specify whether to include lowercase letters")
     boolean includeLower,
     
     @NotNull(message = "Please specify whether to include number")
     boolean includeNumber,

     @NotNull(message = "Please specify whether to include symbols")
     boolean includeSymbols
) {
} 
