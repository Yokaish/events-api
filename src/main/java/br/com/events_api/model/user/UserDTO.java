package br.com.events_api.model.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserDTO(
        @NotBlank
        @Size(min = 3, max = 255)
        String name,

        @NotBlank
        @Email
        String email
) {

    public UserDTO(User user) {
        this(user.getName(), user.getEmail());
    }

}
