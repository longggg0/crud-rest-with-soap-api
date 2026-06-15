package com.example.task02.client;

import com.example.task02.service.TemplateService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class UserSoapClient {

    private RestClient restClient;
    private TemplateService templateService;

    //create soap
    public String createUser(String name, String email, String position, int age){

        String soapBody = templateService.render("/templates/soap/create-user.ftl", Map.of(
                "name",name,
                "email",email,
                "position",position,
                "age",age
        ));

        return restClient.post()
                .uri("/ws")
                .contentType(MediaType.TEXT_XML)
                .body(soapBody)
                .retrieve()
                .body(String.class);
    }

    //get by id
    public String getProductById(Long id){
        String soapBody = templateService.render("/templates/soap/get-user.ftl", Map.of(
                "id", id
        ));
        return restClient.post()
                .uri("/ws")
                .contentType(MediaType.TEXT_XML)
                .body(soapBody)
                .retrieve()
                .body(String.class);
    }

    //get all
    public String getAllProduct(){
        String soapBody = templateService.render("/templates/soap/get-all-users.ftl", Map.of());
        return restClient.post()
                .uri("/ws")
                .contentType(MediaType.TEXT_XML)
                .body(soapBody)
                .retrieve()
                .body(String.class);
    }

    // ── UPDATE ───────────────────────────────────────────────
    public String updateUser(Long id, String name, int age, String email, String position) {
        String soapBody = templateService.render("soap/update-user.ftl", Map.of(
                "id", id,
                "name", name,
                "age", age,
                "email", email,
                "position", position
        ));

        return restClient.post()
                .uri("/ws")
                .contentType(MediaType.TEXT_XML)
                .body(soapBody)
                .retrieve()
                .body(String.class);
    }

    // ── DELETE ───────────────────────────────────────────────
    public String deleteUser(Long id) {
        String soapBody = templateService.render("soap/delete-user.ftl", Map.of(
                "id", id
        ));

        return restClient.post()
                .uri("/ws")
                .contentType(MediaType.TEXT_XML)
                .body(soapBody)
                .retrieve()
                .body(String.class);
    }

}
