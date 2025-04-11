package net.herit.apidemo;

import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api", produces = MediaType.APPLICATION_JSON_VALUE)
public class Controller {
    @GetMapping(value = "/valid/test")
    public ResponseEntity<ResponseBase> validApiTest(@Valid @RequestBody RequestBodyEntity entity) {
        return ResponseEntity.ok(new ResponseBase(ResponseResult.builder().code(200).build()));
    }
}
