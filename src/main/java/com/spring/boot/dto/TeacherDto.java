package com.spring.boot.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TeacherDto {

    private Long id ;
    private String username ;
//    @JsonIgnore
    private String password ;


    public TeacherDto(String username, String password) {
        this.username = username;
        this.password = password;
    }

}
