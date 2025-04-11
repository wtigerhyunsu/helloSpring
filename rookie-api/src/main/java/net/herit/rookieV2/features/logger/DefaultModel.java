package net.herit.rookieV2.features.logger;

import javax.validation.constraints.NotNull;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class DefaultModel {

	@NotNull
	@ApiModelProperty(required = true, example = "data")
	public String data;
}
