package org.example.Exception;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GlobalExceptionHandler {

    private static final Logger logger =
            LogManager.getLogger(GlobalExceptionHandler.class);

    public static void handle(Exception e) {

        if (e instanceof StudentNotFound) {

            logger.warn("{}", e.getMessage());
            System.out.println(e.getMessage());

        } else if (e instanceof InvalidInputException) {

            logger.error("Invalid Input", e);
            System.out.println("invalid input");

        } else {

            logger.error("Unexpected error occurred", e);
            System.out.println("Something went wrong.");
        }
    }
}