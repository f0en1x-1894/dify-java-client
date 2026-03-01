package xyz.f0en1x.tool.dify.validation;

import org.junit.jupiter.api.Test;
import xyz.f0en1x.tool.dify.exception.DifyRequestValidationException;
import xyz.f0en1x.tool.dify.model.kb.dataset.CreateDatasetRequest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for ValidationUtils
 */
class ValidationUtilsTest {

    @Test
    void testValidateWithNullObjectThrowsException() {
        DifyRequestValidationException exception = assertThrows(DifyRequestValidationException.class, () -> {
            ValidationUtils.validate(null);
        });
        assertEquals("Object to validate cannot be null", exception.getMessage());
    }

    @Test
    void testValidateWithValidObjectPasses() {
        CreateDatasetRequest request = new CreateDatasetRequest();
        request.setName("Test Dataset");

        assertDoesNotThrow(() -> ValidationUtils.validate(request));
    }

    @Test
    void testValidateWithNullNonnullFieldThrowsException() {
        CreateDatasetRequest request = new CreateDatasetRequest();

        DifyRequestValidationException exception = assertThrows(DifyRequestValidationException.class, () -> {
            ValidationUtils.validate(request);
        });
        assertTrue(exception.getMessage().contains("name"));
        assertTrue(exception.getMessage().contains("cannot be null"));
    }

    @Test
    void testValidateWithNullableFieldAllowed() {
        CreateDatasetRequest request = new CreateDatasetRequest();
        request.setName("Test Dataset");
        request.setDescription(null);

        assertDoesNotThrow(() -> ValidationUtils.validate(request));
    }

    @Test
    void testGetValidationErrorsReturnsEmptyListForValidObject() {
        CreateDatasetRequest request = new CreateDatasetRequest();
        request.setName("Test Dataset");

        List<String> errors = ValidationUtils.getValidationErrors(request);
        assertTrue(errors.isEmpty());
    }

    @Test
    void testGetValidationErrorsReturnsErrorsForInvalidObject() {
        CreateDatasetRequest request = new CreateDatasetRequest();

        List<String> errors = ValidationUtils.getValidationErrors(request);
        assertFalse(errors.isEmpty());
        assertEquals(1, errors.size());
        assertTrue(errors.get(0).contains("name"));
    }

    @Test
    void testGetValidationErrorsWithNullObject() {
        List<String> errors = ValidationUtils.getValidationErrors(null);
        assertFalse(errors.isEmpty());
        assertEquals(1, errors.size());
        assertEquals("Object to validate cannot be null", errors.get(0));
    }

    @Test
    void testIsValidReturnsTrueForValidObject() {
        CreateDatasetRequest request = new CreateDatasetRequest();
        request.setName("Test Dataset");

        assertTrue(ValidationUtils.isValid(request));
    }

    @Test
    void testIsValidReturnsFalseForInvalidObject() {
        CreateDatasetRequest request = new CreateDatasetRequest();

        assertFalse(ValidationUtils.isValid(request));
    }

    @Test
    void testIsValidReturnsFalseForNullObject() {
        assertFalse(ValidationUtils.isValid(null));
    }
}
