package com.phelipe.link_aggregator.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.URL;

public record LinkRequest(
        @NotBlank @URL @Size(max = 2048) String url,
        @Size(max = 255) String title,
        String description
) {
}