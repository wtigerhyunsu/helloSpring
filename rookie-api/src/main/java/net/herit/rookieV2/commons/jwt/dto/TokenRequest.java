package net.herit.rookieV2.commons.jwt.dto;

import javax.validation.Valid;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import net.herit.rookieV2.commons.dto.model.AccountModel;
import lombok.Data;

@Data
public class TokenRequest {
	
	@Valid @NotNull
	private AccountModel account;
	@Valid @NotNull @JsonProperty("user_id")
	private String userId;
	@Valid @Min(value=1) @JsonProperty("application_id")
	private int applicationId;
	@Valid @Min(value=1) @JsonProperty("expiration_hour")
	private int expirationHour;

}
