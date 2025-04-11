package net.herit.rookieV2.features.auth;

import net.herit.rookieV2.commons.dto.request.AuthRequest;
import net.herit.rookieV2.features.logger.DefaultModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthRequestDto extends AuthRequest {
	private DefaultModel data;

}
