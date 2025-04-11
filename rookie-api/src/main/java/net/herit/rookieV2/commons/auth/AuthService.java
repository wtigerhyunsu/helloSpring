package net.herit.rookieV2.commons.auth;

import org.springframework.stereotype.Service;

import net.herit.rookieV2.commons.logger.CallLogger;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {
	private final CallLogger callLogger;
	
	public boolean authTokenCheck(String loginId, String authToken, String svcId, String terminalId) {
		callLogger.info("authTokenCheck 로직 추가가 필요합니다. :: net.herit.rookieV2.commons.auth.AuthService");
		return true;
	}
	
	public boolean jwtCheck() {
		callLogger.info("jwtCheck 로직 추가가 필요합니다. :: net.herit.rookieV2.commons.auth.AuthService");
		return true;
	}
}
