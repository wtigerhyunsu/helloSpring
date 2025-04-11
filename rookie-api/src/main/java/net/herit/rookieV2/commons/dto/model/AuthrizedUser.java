package net.herit.rookieV2.commons.dto.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthrizedUser {
	@JsonProperty("login_id")
	private String loginId;
	@JsonProperty("auth_token")
	private String authToken;
}
