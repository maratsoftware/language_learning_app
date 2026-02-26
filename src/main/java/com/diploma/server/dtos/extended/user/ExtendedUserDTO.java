package com.diploma.server.dtos.extended.user;

import java.util.List;

import com.diploma.server.dtos.standart.dictionary.FavoriteWordDTO;
import com.diploma.server.dtos.standart.user.UserDTO;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
public class ExtendedUserDTO extends UserDTO {
    
    private List<FavoriteWordDTO> favoriteWords;
}
