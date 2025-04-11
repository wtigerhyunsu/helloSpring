package net.herit.rookieV2.commons.dto.model;

import net.herit.rookieV2.commons.dto.response.Response;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FailModel implements Response {

    private Integer code;
    private String description;
    
	@Override
	public int resultCode() {
		return code;
	}
    
    
    
}