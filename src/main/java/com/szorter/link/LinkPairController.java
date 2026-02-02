package com.szorter.link;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
public class LinkPairController {

    private final LinkPairService linkPairService;

    public LinkPairController(LinkPairService linkPairService) {
        this.linkPairService = linkPairService;
    }

    @PostMapping("/api/shorten")
    public LinkPair shorten(@RequestBody LinkPair linkPair) {
        return linkPairService.createLink(linkPair.getOriginalUrl(), 5);
    }

    @GetMapping("/s/{id}")
    public ResponseEntity<Void> redirect(@PathVariable String id) {
        LinkPair link = linkPairService.getLink(id);
        //TODO: Is usingRedirectView viable here? Would it be better?
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(link.getOriginalUrl()))
                .build();


    }

}
