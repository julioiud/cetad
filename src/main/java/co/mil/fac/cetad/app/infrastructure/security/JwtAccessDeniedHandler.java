package co.mil.fac.cetad.app.infrastructure.security;

import co.mil.fac.cetad.app.infrastructure.constant.Messages;
import co.mil.fac.cetad.app.infrastructure.dto.ErrorDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.databind.SerializationFeature;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.LocalDateTime;

@Component
@Slf4j
public class JwtAccessDeniedHandler implements AccessDeniedHandler {

    private final ObjectMapper objectMapper;

    public JwtAccessDeniedHandler() {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
        this.objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response,
                      AccessDeniedException accessDeniedException) throws IOException {
        
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        
        if (auth == null || auth.getName().equals("anonymousUser")) {
            log.warn(Messages.SECURITY_ACCESS_DENIED_NOT_AUTHENTICATED, request.getRequestURI());
            
            ErrorDTO errorDTO = ErrorDTO.builder()
                    .error(Messages.SECURITY_UNAUTHORIZED_ERROR)
                    .status(HttpServletResponse.SC_UNAUTHORIZED)
                    .message(Messages.SECURITY_UNAUTHORIZED_MESSAGE)
                    .date(LocalDateTime.now())
                    .build();

            response.setContentType(MediaType.APPLICATION_JSON_VALUE);
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write(objectMapper.writeValueAsString(errorDTO));
        } else {
            log.warn(Messages.SECURITY_ACCESS_DENIED_NO_PERMISSIONS, auth.getName(), request.getRequestURI());
            
            ErrorDTO errorDTO = ErrorDTO.builder()
                    .error(Messages.SECURITY_FORBIDDEN_ERROR)
                    .status(HttpServletResponse.SC_FORBIDDEN)
                    .message(Messages.SECURITY_FORBIDDEN_MESSAGE)
                    .date(LocalDateTime.now())
                    .build();

            response.setContentType(MediaType.APPLICATION_JSON_VALUE);
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.getWriter().write(objectMapper.writeValueAsString(errorDTO));
        }
    }
}

