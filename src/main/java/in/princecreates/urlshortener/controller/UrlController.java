package in.princecreates.urlshortener.controller;

import in.princecreates.urlshortener.dto.CreateUrlRequest;
import in.princecreates.urlshortener.dto.CreateUrlResponse;
import in.princecreates.urlshortener.model.Url;
import in.princecreates.urlshortener.service.UrlService;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping(("/api/v1/urls"))
public class UrlController {

    private final UrlService urlService;

    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }

    @PostMapping
    public CreateUrlResponse createShortUrl(@Valid @RequestBody CreateUrlRequest request) {

        return urlService.createShortUrl(request);

    }

}