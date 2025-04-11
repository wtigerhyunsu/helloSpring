package net.herit.rookieV2.commons.dto.response;

import net.herit.rookieV2.commons.exception.CommonException;

public interface Response {
	int resultCode() ;

	default int getHttpResponseCode(int code) throws CommonException {
		return HttpResponseStatus.findResCodeByCode(code);
	}
}
