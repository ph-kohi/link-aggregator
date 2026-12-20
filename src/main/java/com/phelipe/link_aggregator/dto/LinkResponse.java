package com.phelipe.link_aggregator.dto;

import com.phelipe.link_aggregator.model.Link;

import java.time.LocalDateTime;

public record LinkResponse(
        Long id,
        String url,
        String title,
        String description,
        LocalDateTime createdAt
) {
    public static LinkResponse from(Link link) {
        return new LinkResponse(
                link.getId(),
                link.getUrl(),
                link.getTitle(),
                link.getDescription(),
                link.getCreatedAt()
        );
    }
}