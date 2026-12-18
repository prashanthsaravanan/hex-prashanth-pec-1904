package com.model;

public class Review1 {
    private int id;
    private double rating;
    private String review_text;
    private Product product;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public String getReview_text() {
        return review_text;
    }

    public void setReview_text(String review_text) {
        this.review_text = review_text;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    @Override
    public String toString() {
        return "Review1{" +
                "id=" + id +
                ", rating=" + rating +
                ", review_text='" + review_text + '\'' +
                ", product=" + product +
                '}';
    }
}

