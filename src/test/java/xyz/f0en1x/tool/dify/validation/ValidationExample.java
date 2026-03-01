package xyz.f0en1x.tool.dify.validation;

import xyz.f0en1x.tool.dify.exception.DifyRequestValidationException;
import xyz.f0en1x.tool.dify.model.kb.dataset.CreateDatasetRequest;
import xyz.f0en1x.tool.dify.model.kb.dataset.CreateDatasetRequest.IndexingTechniqueEnum;
import xyz.f0en1x.tool.dify.model.kb.dataset.CreateDatasetRequest.PermissionEnum;
import xyz.f0en1x.tool.dify.model.kb.dataset.CreateDatasetRequest.ProviderEnum;

import java.util.List;

/**
 * Example demonstrating how to use the validation framework
 */
public class ValidationExample {

    public static void main(String[] args) {
        System.out.println("=== Validation Framework Examples ===\n");

        // Example 1: Valid object
        example1_ValidObject();

        // Example 2: Invalid object - missing @Nonnull field
        example2_InvalidObject();

        // Example 3: Using getValidationErrors instead of throwing
        example3_CollectErrors();

        // Example 4: Using isValid for quick checks
        example4_QuickValidityCheck();

        // Example 5: Nullable fields are allowed to be null
        example5_NullableFields();
    }

    private static void example1_ValidObject() {
        System.out.println("--- Example 1: Valid Object ---");
        CreateDatasetRequest request = new CreateDatasetRequest();
        request.setName("My Knowledge Base");
        request.setDescription("A test knowledge base");
        request.setIndexingTechnique(IndexingTechniqueEnum.HIGH_QUALITY);
        request.setPermission(PermissionEnum.ONLY_ME);
        request.setProvider(ProviderEnum.VENDOR);

        try {
            ValidationUtils.validate(request);
            System.out.println("✓ Validation passed!\n");
        } catch (DifyRequestValidationException e) {
            System.out.println("✗ Validation failed: " + e.getMessage() + "\n");
        }
    }

    private static void example2_InvalidObject() {
        System.out.println("--- Example 2: Invalid Object (@Nonnull field is null) ---");
        CreateDatasetRequest request = new CreateDatasetRequest();

        try {
            ValidationUtils.validate(request);
            System.out.println("✓ Validation passed!\n");
        } catch (DifyRequestValidationException e) {
            System.out.println("✗ Validation failed: " + e.getMessage() + "\n");
        }
    }

    private static void example3_CollectErrors() {
        System.out.println("--- Example 3: Collect Errors (instead of throwing) ---");
        CreateDatasetRequest request = new CreateDatasetRequest();

        List<String> errors = ValidationUtils.getValidationErrors(request);
        if (errors.isEmpty()) {
            System.out.println("✓ No validation errors\n");
        } else {
            System.out.println("✗ Validation errors found:");
            errors.forEach(error -> System.out.println("  - " + error));
            System.out.println();
        }
    }

    private static void example4_QuickValidityCheck() {
        System.out.println("--- Example 4: Quick Validity Check ---");

        CreateDatasetRequest validRequest = new CreateDatasetRequest();
        validRequest.setName("Valid Dataset");

        CreateDatasetRequest invalidRequest = new CreateDatasetRequest();

        System.out.println("Valid request is valid: " + ValidationUtils.isValid(validRequest));
        System.out.println("Invalid request is valid: " + ValidationUtils.isValid(invalidRequest));
        System.out.println();
    }

    private static void example5_NullableFields() {
        System.out.println("--- Example 5: Nullable Fields (allowed to be null) ---");
        CreateDatasetRequest request = new CreateDatasetRequest();
        request.setName("My Dataset");
        request.setDescription(null);
        request.setIndexingTechnique(null);

        try {
            ValidationUtils.validate(request);
            System.out.println("✓ Validation passed! @Nullable fields can be null.\n");
        } catch (DifyRequestValidationException e) {
            System.out.println("✗ Validation failed: " + e.getMessage() + "\n");
        }
    }
}
