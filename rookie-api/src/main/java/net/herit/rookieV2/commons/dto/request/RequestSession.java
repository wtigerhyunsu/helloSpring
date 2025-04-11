package net.herit.rookieV2.commons.dto.request;

import javax.servlet.http.HttpServletRequest;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RequestSession {
	private String uri;
	private RequestHeader header;
	private RequestBody body;

	public void setFromServletRequest(HttpServletRequest request) {
		
		this.uri = request.getRequestURI();
		this.header = new RequestHeader(request);
	}
}
