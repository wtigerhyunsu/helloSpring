package net.herit.rookieV2.commons.dto.response;

import net.herit.rookieV2.commons.dto.model.SuccessModel;
import lombok.Data;

@Data
public class SuccessResponse implements Response {

    private SuccessModel result;

    public SuccessResponse(){
        setResult(new SuccessModel());
    }

	@Override
	public int resultCode() {
		return result.getCode();
	}

}