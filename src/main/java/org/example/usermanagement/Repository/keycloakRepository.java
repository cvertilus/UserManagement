package org.example.usermanagement.Repository;


import feign.FeignException;
import org.example.usermanagement.Model.UsersDTO;
import org.example.usermanagement.Repository.FeignClient.KeycloakFeign;
import org.example.usermanagement.security.keycloakConfig.KeycloakConfiguration;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import javax.ws.rs.BadRequestException;
import javax.ws.rs.InternalServerErrorException;
import javax.ws.rs.NotFoundException;
import java.util.List;
import java.util.Map;

@Repository
public class keycloakRepository implements UserRepository {
    @Value("${keycloak.realm}")
    private String realm;
    @Value("${keycloak.clientid}")
    private String clientId;
    @Value("${keycloak.clientsecret}")
    private String clientSecret;


    private final Keycloak keycloak;

    private final KeycloakFeign keycloakFeign;

    private KeycloakConfiguration keycloakConfig;

    public keycloakRepository(Keycloak keycloak, KeycloakFeign keycloakFeign) {
        this.keycloak = keycloak;
        this.keycloakFeign = keycloakFeign;

    }


    @Override
    public List<UsersDTO> getAllUsers() {
        return List.of();
    }

    @Override
    public UsersDTO findByUsername(String username) {
        List<UserRepresentation> users = keycloak.realm(realm).users().search(username);
        if(users.isEmpty()){ return null;}
        UserRepresentation user = users.get(0);
        UsersDTO userDTO = new UsersDTO();
        userDTO.setId(user.getId());
        userDTO.setUsername(user.getUsername());
        userDTO.setFirstName(user.getFirstName());
        userDTO.setLastName(user.getLastName());
        userDTO.setEmail(user.getEmail());
        return userDTO;
    }

    @Override
    public UsersDTO findById(String id) {
        return null;
    }

    @Override
    public UsersDTO updateUser(String id, UsersDTO user) {
        return null;
    }

    @Override
    public void deleteUser(String id) {

    }

    @Override
    public Map<String, String> loginUser(String username, String password) {
        if(findByUsername(username) == null){
           throw new NotFoundException("user not found");
        }
        MultiValueMap<String, String> formData = createFormData(username, password);
        try{
            Map<String, Object> response = keycloakFeign.getToken(formData);
            String accessToken = (String) response.get("access_token");
            return Map.of("accessToken", accessToken);
        }
        catch (FeignException e) {
            throw new BadRequestException("Invalid username or password");
        }
        catch (Exception e){
            throw new InternalServerErrorException("Internal server error");
        }

    }

    private MultiValueMap<String, String> createFormData(String username, String password){
        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        formData.add("client_id", clientId);
        formData.add("client_secret", clientSecret);
        formData.add("grant_type", "password");
        formData.add("username", username);
        formData.add("password", password);
        return formData;
    }
}
