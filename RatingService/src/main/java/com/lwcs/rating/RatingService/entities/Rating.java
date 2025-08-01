package com.lwcs.rating.RatingService.entities;


import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("user_ratings")
@Data
public class Rating {


    private String ratingId;
    private String userId;
    private String hotelId;
    private int rating;
    private String feedback;


}
