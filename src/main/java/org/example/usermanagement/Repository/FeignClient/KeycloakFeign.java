package org.example.usermanagement.Repository.FeignClient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import org.springframework.util.MultiValueMap;
import java.util.Map;

@FeignClient(name="keycloak", url = "${keycloak.token}")
public interface KeycloakFeign {
    @RequestMapping(method = RequestMethod.POST)
    Map<String, Object> getToken(@RequestBody MultiValueMap<String, String> formData);


}
