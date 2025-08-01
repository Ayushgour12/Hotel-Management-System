package com.lcwd.user.service.UserService.entities;

import jakarta.persistence.*;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "micro_users")
public class User {

    @Id
    @Column
    private String userId;

    @Column
    private String name;

    @Column
    private String email;

    @Column
    private String about;

    @Transient
    private List<Rating> ratings = new ArrayList<>();

}
