package net.herit.rookieV2.commons.dto.request;

import net.herit.rookieV2.commons.dto.model.AuthrizedUser;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
public class RequestBody {
	private Account account;

	@Data
	@ToString
	public class Account {
		
		public Account(AuthrizedUser authrizedUser) {
			setLoginId(authrizedUser.getLoginId());
			setAuthToken(authrizedUser.getAuthToken());
		}
		
		private String loginId;
		private String authToken;
				
	}
}
