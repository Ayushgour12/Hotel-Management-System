package com.lcwd.user.service.UserService.external.services;

import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(name = "HOTELSERVICE")
public interface HotelService {

}
