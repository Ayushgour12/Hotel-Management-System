package com.lcwd.user.service.UserService.services.impl;

import com.lcwd.user.service.UserService.entities.Hotel;
import com.lcwd.user.service.UserService.entities.Rating;
import com.lcwd.user.service.UserService.entities.User;
import com.lcwd.user.service.UserService.exceptions.ResourceNotFoundException;
import com.lcwd.user.service.UserService.external.services.HotelService;
import com.lcwd.user.service.UserService.repositories.UserRepository;
import com.lcwd.user.service.UserService.services.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;

@Service
public class UserServiceImpl implements UserService {

 @Autowired
 private UserRepository userRepository;

 @Autowired
 private RestTemplate restTemplate;

 @Autowired
 private HotelService hotelService;

 private Logger logger = LoggerFactory.getLogger(UserService.class);

    @Override
    public User saveUser(User user) {
       String randomUserId = UUID.randomUUID().toString();
       user.setUserId(randomUserId);
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public User getUser(String userId) {
        User user =  userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User with given id not found on server! " + userId));


     Rating[] ratingsOfUser =  restTemplate.getForObject("http://RATINGSERVICE/ratings/users/"+user.getUserId() , Rating[].class);

     logger.info("{} " , ratingsOfUser);

     List<Rating> ratings =  Arrays.stream(ratingsOfUser).toList();

     if(ratings == null || ratings.isEmpty()) {
         logger.info("Ratings not found for user with id {} ", userId);
         throw new ResourceNotFoundException("Ratings not found for user with id " + userId);
     }

     List<Rating> ratingList = ratings.stream().map(rating -> {
      // api call for hotel service to get the hotel
         ResponseEntity<Hotel> forEntity = restTemplate.getForEntity("http://HOTELSERVICE/hotels/" + rating.getHotelId() , Hotel.class);
//         Hotel hotel = forEntity.getBody(); yeh data aa raha hai rest template se
         Hotel hotel = hotelService.getHotel(rating.getHotelId());   // yeh aa raha hai feign client se

         if(hotel == null) {
            logger.info("Hotel with id {} not found", rating.getHotelId());
            throw new ResourceNotFoundException("Hotel with id " + rating.getHotelId() + " not found");
         }
         logger.info("response status code {} ", forEntity.getStatusCode());

         //set the hotel to rating
         rating.setHotel(hotel);
         // return the rating
         return rating;

      }).collect(Collectors.toList());
     user.setRatings(ratings);

     return user;


    }
}
