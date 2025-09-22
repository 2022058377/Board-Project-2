package com.example.registrationweb.service;

import com.example.registrationweb.exception.user.UserAlreadyExistsException;
import com.example.registrationweb.exception.user.UserNotFoundException;
import com.example.registrationweb.model.entity.UserEntity;
import com.example.registrationweb.model.user.User;
import com.example.registrationweb.model.user.UserAuthenticationResponse;
import com.example.registrationweb.model.user.UserLoginRequestBody;
import com.example.registrationweb.model.user.UserSignUpRequestBody;
import com.example.registrationweb.repository.UserEntityRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService implements UserDetailsService {

    @Autowired private UserEntityRepository userEntityRepository;

    @Autowired private BCryptPasswordEncoder passwordEncoder;

    @Autowired private JwtService jwtService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return getUserEntityByUsername(username);
    }

    public User signUp(UserSignUpRequestBody body) {
        userEntityRepository.findByUsername(body.username())
                .ifPresent(user -> {
                    throw new UserAlreadyExistsException(user.getUsername());
                });

        var userEntity = userEntityRepository.save(
                UserEntity.of(
                        body.username(),
                        passwordEncoder.encode(body.password()),
                        body.name(),
                        body.email()
                )
        );

        return User.from(userEntity);
    }

    public UserAuthenticationResponse authenticate(@Valid UserLoginRequestBody body) {

        var userEntity = getUserEntityByUsername(body.username());

        if(passwordEncoder.matches(body.password(), userEntity.getPassword())) {

            var accessToken = jwtService.generateAccessToken(userEntity);
            return new  UserAuthenticationResponse(accessToken);
        } else {
            throw new UserNotFoundException();
        }
    }

    private UserEntity getUserEntityByUsername(String username){
        return userEntityRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException(username));
    }
}
