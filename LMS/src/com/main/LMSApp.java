package com.main;

import com.controller.AuthController;
import com.dao.AuthDao;
import com.dao.impl.AuthDaoImpl;
import com.enums.Role;
import com.exception.InvalidCredentialException;

import java.security.InvalidAlgorithmParameterException;
import java.util.Scanner;

public class LMSApp {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        AuthController authController = new AuthController();
        while(true) {
            authController.displayMenu();
            int input = scanner.nextInt();

            if (input == 0) {
                break;
            }

            switch (input) {
                case 1 -> {
                    authController.login();
                }
                case 2 -> {
                    authController.signup();
                    IO.println("signup successfully, please login");
                }
                default -> { }
            }
        }
        IO.println("-----------------------------");
        scanner.close();
    }
}
