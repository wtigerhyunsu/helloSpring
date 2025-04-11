package net.herit.rookieV2.base.bases;

import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;

import net.herit.rookieV2.commons.jwt.properties.JwtProperties;
import net.herit.rookieV2.commons.logger.CallLogger;
import net.herit.rookieV2.commons.util.JwtUtil;

@SpringBootTest
@AutoConfigureMockMvc
@ExtendWith(SpringExtension.class)
public class SpringBootBase extends BaseTest {

	@Autowired
	protected MockMvc mockMvc;

    @Autowired
    protected ObjectMapper objectMapper;
    
    @Autowired
    protected JwtUtil jwtTokenUtil;

    @Autowired
    protected JwtProperties jwtProperties;
    
    @Autowired
    protected CallLogger callLogger;
    
}
