package com.storemanager.storemanager.user.token;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockHttpServletResponse;

import static com.storemanager.storemanager.user.token.UserTokenInterceptor.HEADER_TOKEN;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserTokenInterceptorTest {

    @Mock
    private UserTokenService userTokenService;

    @Mock
    private  HttpServletRequest request;

    @InjectMocks
    private UserTokenInterceptor interceptor;


    @Test
    void preHandle_tokenValid() {
        String token = "1234567890";
        HttpServletResponse response = new MockHttpServletResponse();
        when(request.getHeader(HEADER_TOKEN)).thenReturn(token);
        when(userTokenService.isValid(token)).thenReturn(true);
        assertTrue(interceptor.preHandle(request, response, null));
        verify(userTokenService).isValid(token);
    }

    @Test
    void preHandle_tokenInvalid() {
        String token = "1234567890";
        HttpServletResponse response = new MockHttpServletResponse();
        when(request.getHeader(HEADER_TOKEN)).thenReturn(token);
        when(userTokenService.isValid(token)).thenReturn(false);
        assertFalse(interceptor.preHandle(request, response, null));
        verify(userTokenService).isValid(token);
        assertEquals(HttpServletResponse.SC_UNAUTHORIZED, response.getStatus());
    }
}