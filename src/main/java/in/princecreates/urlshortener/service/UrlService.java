package in.princecreates.urlshortener.service;

import in.princecreates.urlshortener.dto.CreateUrlRequest;
import in.princecreates.urlshortener.dto.CreateUrlResponse;
import in.princecreates.urlshortener.model.Url;

import java.util.Optional;

public interface UrlService {

    CreateUrlResponse createShortUrl(CreateUrlRequest request);
    Url getByShortCode(String shortCode);

}