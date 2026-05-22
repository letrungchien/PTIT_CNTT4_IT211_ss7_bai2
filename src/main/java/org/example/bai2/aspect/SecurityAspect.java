package org.example.bai2.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    // Giả lập user hiện tại
    private String currentUserRole = "VIP";

    @Before("execution(* org.example.bai2.service.ProductService.add*(..))")
    public void verifyUser(JoinPoint joinPoint) {

        if (!"ADMIN".equals(currentUserRole)) {

            System.out.println("!! TRUY CẬP BỊ TỪ CHỐI !!");

            throw new RuntimeException(
                    "User không có quyền thực hiện thao tác này!"
            );
        }

    }
}