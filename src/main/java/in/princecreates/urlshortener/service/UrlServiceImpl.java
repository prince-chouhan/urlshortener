package in.princecreates.urlshortener.service;

import in.princecreates.urlshortener.dto.CreateUrlRequest;
import in.princecreates.urlshortener.dto.CreateUrlResponse;
import in.princecreates.urlshortener.exception.UrlNotFoundException;
import in.princecreates.urlshortener.model.Url;
import in.princecreates.urlshortener.repository.UrlRepository;
import in.princecreates.urlshortener.util.Base62Encoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class UrlServiceImpl implements UrlService {

    private final UrlRepository urlRepository;
    private final CounterService counterService;

    public UrlServiceImpl(
            UrlRepository urlRepository,
            CounterService counterService) {

        this.urlRepository = urlRepository;
        this.counterService = counterService;
    }

    @Override
    public CreateUrlResponse createShortUrl(CreateUrlRequest request) {
        Optional<Url> existingUrl =
                urlRepository.findByOriginalUrl(request.getOriginalUrl());

        if (existingUrl.isPresent()) {
            Url url = existingUrl.get();

            return CreateUrlResponse.builder()
                    .originalUrl(url.getOriginalUrl())
                    .shortUrl("http://localhost:8080/" + url.getShortCode())
                    .build();
        }


        Url url = Url.builder()
                .originalUrl(request.getOriginalUrl())
                .shortCode(generateShortCode())
                .createdAt(LocalDateTime.now())
                .build();

        Url savedUrl = urlRepository.save(url);

        return CreateUrlResponse.builder()
                .originalUrl(savedUrl.getOriginalUrl())
                .shortUrl("http://localhost:8080/" + savedUrl.getShortCode())
                .build();
    }

    @Override
    public Url getByShortCode(String shortCode) {

        return urlRepository.findByShortCode(shortCode)
                .orElseThrow(() ->
                        new UrlNotFoundException("Short URL not found"));
    }

    private String generateShortCode() {
        long sequence = counterService.getNextSequence("urlCounter");

        return Base62Encoder.encode(sequence);
    }

}