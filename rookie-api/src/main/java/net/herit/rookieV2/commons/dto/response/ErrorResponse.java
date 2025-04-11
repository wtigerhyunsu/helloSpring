package net.herit.rookieV2.commons.dto.response;

import net.herit.rookieV2.commons.dto.model.FailModel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper=false)
public class ErrorResponse implements Response {
    
    private FailModel result;

	@Override
	public int resultCode() {
		return result.getCode();
	}
}