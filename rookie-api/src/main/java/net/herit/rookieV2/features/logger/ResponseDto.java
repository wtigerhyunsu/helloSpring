package net.herit.rookieV2.features.logger;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import net.herit.rookieV2.commons.dto.model.SuccessModel;
import net.herit.rookieV2.commons.dto.response.Response;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResponseDto implements Response {

	@Valid @NotNull
	private SuccessModel result;

	@Override
	public int resultCode() {
		return result.getCode();
	}
}
