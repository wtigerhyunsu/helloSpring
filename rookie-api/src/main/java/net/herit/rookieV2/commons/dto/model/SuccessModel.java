package net.herit.rookieV2.commons.dto.model;

import net.herit.rookieV2.commons.dto.response.HttpResponseStatus;
import net.herit.rookieV2.commons.dto.response.Response;
import lombok.Data;

@Data
public class SuccessModel implements Response {
    
    private int code;
    
    public SuccessModel(){
        setCode(HttpResponseStatus.SUCCESS.getCode());
    }

	@Override
	public int resultCode() {
		return code;
	}
}