package com.phelipe.link_aggregator.exception;

public class LinkNotFoundException extends RuntimeException {

    public LinkNotFoundException(Long id) {
        super("Link not found: " + id);
    }
}