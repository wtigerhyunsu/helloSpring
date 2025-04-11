package net.herit.rookieV2.commons.validation;

import net.herit.rookieV2.commons.exception.CommonException;
import net.herit.rookieV2.commons.validation.body.CustomValid;

@CustomValid
public interface CustomValidation {
    public String isValid() throws CommonException;
}