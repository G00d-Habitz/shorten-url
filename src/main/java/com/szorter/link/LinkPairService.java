package com.szorter.link;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.Random;


@Service
public class LinkPairService {

    private static final String POSSIBLE_CHARS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789$-_.+!*'(),";

    private final LinkPairRepository linkPairRepository;

    private final Random random = new SecureRandom();

    public LinkPairService(LinkPairRepository linkPairRepository) {
        this.linkPairRepository = linkPairRepository;
    }

    public LinkPair getLink(String id) {
        return linkPairRepository.findById(id).orElse(null);
    }

    @Transactional
    public LinkPair createLink(String url, int length) {
        if (url == null || url.isBlank()) throw new IllegalArgumentException("URL cannot be empty");
        if (url.startsWith("http://")) throw new IllegalArgumentException("Unsafe links are not permitted");
        if (!url.startsWith("https://")) url = "https://"+url;

        String shortened = this.createRandomUrl(length);
        LinkPair newEntry = new LinkPair(shortened, url);
        return linkPairRepository.save(newEntry);
    }

    public String createRandomUrl(int length) {
        StringBuilder result = new StringBuilder(length);
        for(int attempt = 0; attempt < 10; attempt++) {
            result.setLength(0);
            for (int i = 0; i < length; i++) {
                result.append(POSSIBLE_CHARS.charAt(random.nextInt(POSSIBLE_CHARS.length())));
            }
            String candidate = result.toString();
            if(!linkPairRepository.existsById(candidate)) return candidate;
        }

        throw new IllegalStateException("System is too crowded, increase URL length or re-index");
    }




}
