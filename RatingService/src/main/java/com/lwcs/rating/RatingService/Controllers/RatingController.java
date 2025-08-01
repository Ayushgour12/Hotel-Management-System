package com.lwcs.rating.RatingService.Controllers;


import com.lwcs.rating.RatingService.entities.Rating;
import com.lwcs.rating.RatingService.service.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ratings")
public class RatingController {

    @Autowired
    private RatingService ratingservice;
    //create rating

    @PostMapping
    public ResponseEntity<Rating> create(@RequestBody Rating rating){
         return ResponseEntity.status(HttpStatus.CREATED).body(ratingservice.create(rating));
    }

    //get All
    @GetMapping
    public ResponseEntity<List<Rating>> getRatings(){
        return ResponseEntity.ok(ratingservice.getAllRatings());
    }

    //get all by userId

    @GetMapping("/users/{userId}")
    public ResponseEntity<?> getRatings(@PathVariable String userId) {
        try {
            List<Rating> ratings = ratingservice.getRatingByUserId(userId);
            return ResponseEntity.ok(ratings);
        } catch (Exception e) {
            e.printStackTrace(); // Logs exact issue in console
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Something went wrong: " + e.getMessage());
        }
    }

    //get By id

    @GetMapping("/hotels/{hotelId}")
    public ResponseEntity<List<Rating>> getById(@PathVariable String hotelId){

        return ResponseEntity.ok(ratingservice.getRatingByHotelId(hotelId));
    }

    @DeleteMapping("/all")
    public ResponseEntity<String> deleteAllRatings() {
        ratingservice.deleteAll();
        return ResponseEntity.ok("All ratings deleted successfully.");
    }

}
