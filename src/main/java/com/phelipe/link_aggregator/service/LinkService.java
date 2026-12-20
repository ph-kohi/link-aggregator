package com.phelipe.link_aggregator.service;

import com.phelipe.link_aggregator.dto.LinkRequest;
import com.phelipe.link_aggregator.dto.LinkResponse;
import com.phelipe.link_aggregator.exception.LinkNotFoundException;
import com.phelipe.link_aggregator.model.Link;
import com.phelipe.link_aggregator.repository.LinkRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LinkService {

    private final LinkRepository repository;

    @Transactional
    public LinkResponse create(LinkRequest request) {
        Link link = new Link();
        apply(link, request);
        return LinkResponse.from(repository.save(link));
    }

    @Transactional(readOnly = true)
    public List<LinkResponse> findAll() {
        return repository.findAll().stream().map(LinkResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public LinkResponse findById(Long id) {
        return LinkResponse.from(getOrThrow(id));
    }

    @Transactional
    public LinkResponse update(Long id, LinkRequest request) {
        Link link = getOrThrow(id);
        apply(link, request);
        return LinkResponse.from(link);
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(getOrThrow(id));
    }

    private Link getOrThrow(Long id) {
        return repository.findById(id).orElseThrow(() -> new LinkNotFoundException(id));
    }

    private void apply(Link link, LinkRequest request) {
        link.setUrl(request.url());
        link.setTitle(request.title());
        link.setDescription(request.description());
    }
}