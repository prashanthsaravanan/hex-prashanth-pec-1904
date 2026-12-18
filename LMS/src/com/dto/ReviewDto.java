package com.dto;

public record ReviewDto(
        int id,
        double rating,
        String review_text
) {
}
