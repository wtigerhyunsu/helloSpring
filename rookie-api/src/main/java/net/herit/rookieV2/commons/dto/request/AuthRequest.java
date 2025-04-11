package net.herit.rookieV2.commons.dto.request;

import net.herit.rookieV2.commons.dto.model.AccountModel;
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
public class AuthRequest {
	AccountModel account;

}
