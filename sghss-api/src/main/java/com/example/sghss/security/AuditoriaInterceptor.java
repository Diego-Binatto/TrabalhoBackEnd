package com.example.sghss.security;

import com.example.sghss.entity.Auditoria;
import com.example.sghss.service.AuditoriaService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuditoriaInterceptor implements HandlerInterceptor {

    private final AuditoriaService auditoriaService;

    public AuditoriaInterceptor(AuditoriaService auditoriaService) {
        this.auditoriaService = auditoriaService;
    }

    @Override
    public void afterCompletion(HttpServletRequest request,
                                HttpServletResponse response,
                                Object handler,
                                Exception ex) {

        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();

            Auditoria log = new Auditoria();
            if (auth != null && auth.isAuthenticated()) {
                log.setUsername(auth.getName());
            }
            log.setMetodo(request.getMethod());
            log.setEndpoint(request.getRequestURI());
            log.setIp(request.getRemoteAddr());
            log.setResultado(response.getStatus() < 400 ? "SUCESSO" : "FALHA");
            log.setAcao(request.getMethod());
            log.setDetalhe("Status HTTP: " + response.getStatus());

            auditoriaService.registrar(log);
        } catch (Exception ignored) {
        }
    }
}
