package xyz.f0en1x.tool.dify.validation;

import lombok.var;
import xyz.f0en1x.tool.dify.exception.DifyRequestValidationException;
import xyz.f0en1x.tool.dify.model.kb.dataset.CreateDatasetRequest;

/**
 * Quick start guide for the validation framework
 */
public class QuickStartGuide {

    public static void main(String[] args) {
        System.out.println("===================================");
        System.out.println("Validation Framework Quick Start");
        System.out.println("===================================\n");

        exampleBasicValidation();
        exampleErrorHandling();
        exampleAdvancedValidation();
    }

    /**
     * Example 1: Basic validation with ValidationUtils
     */
    private static void exampleBasicValidation() {
        System.out.println("1. Basic Validation");
        System.out.println("-------------------");

        // Valid request
        CreateDatasetRequest validRequest = new CreateDatasetRequest();
        validRequest.setName("My Knowledge Base");
        validRequest.setDescription("Optional description");

        try {
            ValidationUtils.validate(validRequest);
            System.out.println("✓ Valid request passed validation\n");
        } catch (DifyRequestValidationException e) {
            System.out.println("✗ Validation failed: " + e.getMessage() + "\n");
        }

        // Invalid request
        CreateDatasetRequest invalidRequest = new CreateDatasetRequest();
        invalidRequest.setName(null);

        try {
            ValidationUtils.validate(invalidRequest);
            System.out.println("✓ Valid request passed validation\n");
        } catch (DifyRequestValidationException e) {
            System.out.println("✗ Validation failed: " + e.getMessage() + "\n");
        }
    }

    /**
     * Example 2: Error handling without exceptions
     */
    private static void exampleErrorHandling() {
        System.out.println("2. Error Handling (No Exceptions)");
        System.out.println("----------------------------------");

        CreateDatasetRequest request = new CreateDatasetRequest();
        request.setName(null);

        // Method 1: Check if valid
        if (ValidationUtils.isValid(request)) {
            System.out.println("Request is valid");
        } else {
            System.out.println("Request is invalid");
        }

        // Method 2: Get list of errors
        var errors = ValidationUtils.getValidationErrors(request);
        System.out.println("Errors found: " + errors.size());
        for (String error : errors) {
            System.out.println("  - " + error);
        }
        System.out.println();
    }

    /**
     * Example 3: Advanced validation with Jakarta Bean Validation
     */
    private static void exampleAdvancedValidation() {
        System.out.println("3. Advanced Validation");
        System.out.println("----------------------");

        // Check if Jakarta validation is available
        boolean jakartaAvailable = AdvancedValidationUtils.isJakartaValidationAvailable();
        System.out.println("Jakarta Bean Validation available: " + jakartaAvailable);

        CreateDatasetRequest request = new CreateDatasetRequest();
        request.setName("Valid Dataset");

        // Use advanced validation (supports both JSR-305 and Jakarta annotations)
        try {
            AdvancedValidationUtils.validate(request);
            System.out.println("✓ Advanced validation passed");
        } catch (DifyRequestValidationException e) {
            System.out.println("✗ Advanced validation failed: " + e.getMessage());
        }

        // Or validate only JSR-305 annotations
        try {
            AdvancedValidationUtils.validateJsr305Only(request);
            System.out.println("✓ JSR-305 validation passed");
        } catch (DifyRequestValidationException e) {
            System.out.println("✗ JSR-305 validation failed: " + e.getMessage());
        }

        System.out.println();
    }
}
