package net.herit.apidemo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ResponseBase {
    @JsonProperty("result")
    private ResponseResult responseResult;
}
