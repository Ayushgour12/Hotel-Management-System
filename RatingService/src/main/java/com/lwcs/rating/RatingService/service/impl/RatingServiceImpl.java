package com.lwcs.rating.RatingService.service.impl;

import com.lwcs.rating.RatingService.entities.Rating;
import com.lwcs.rating.RatingService.repository.RatingRepository;
import com.lwcs.rating.RatingService.service.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class RatingServiceImpl implements RatingService {


     @Autowired
   private RatingRepository ratingrepository;


    @Override
    public Rating create(Rating rating) {
        String s = UUID.randomUUID().toString();
        rating.setRatingId(s);
        return (Rating) ratingrepository.save(rating);
    }

    @Override
    public List<Rating> getAllRatings() {
        return ratingrepository.findAll();
    }

    @Override
    public List<Rating> getRatingByUserId(String userId) {
        return ratingrepository.findByUserId(userId).stream()
                .filter(rating -> rating.getRatingId() != null)
                .collect(Collectors.toList());
    }


    @Override
    public List<Rating> getRatingByHotelId(String HotelId) {
        return  ratingrepository.findByHotelId(HotelId);
    }

    @Override
    public void deleteAll() {
        ratingrepository.deleteAll();
    }
}

