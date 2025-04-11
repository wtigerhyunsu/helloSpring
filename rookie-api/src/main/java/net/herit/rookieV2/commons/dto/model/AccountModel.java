package net.herit.rookieV2.commons.dto.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Builder
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
public class AccountModel {
	
	@JsonProperty("login_id")
	@ApiModelProperty(required = false, example = "login_id")
	private String loginId;
	
	@JsonProperty("auth_token")
	@ApiModelProperty(required = false, example="auth_token")
	private String authToken;

}
