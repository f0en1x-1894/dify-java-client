package xyz.f0en1x.tool.dify.validation;

import lombok.extern.slf4j.Slf4j;
import xyz.f0en1x.tool.dify.exception.DifyRequestValidationException;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Advanced validation utility that supports JSR-305 annotations (@Nonnull/@Nullable)
 * and optionally Jakarta Bean Validation (JSR-380) annotations if available on classpath
 *
 * @author f0en1x
 */
@Slf4j
public class AdvancedValidationUtils {

    private static final boolean JAKARTA_VALIDATION_AVAILABLE;
    private static Object validator;

    static {
        boolean available = false;
        try {
            Class.forName("jakarta.validation.Validation");
            Class<?> validationClass = Class.forName("jakarta.validation.Validation");
            Object factory = validationClass.getMethod("buildDefaultValidatorFactory").invoke(null);
            validator = factory.getClass().getMethod("getValidator").invoke(factory);
            available = true;
            log.debug("Jakarta Bean Validation is available and initialized");
        } catch (Exception e) {
            log.debug("Jakarta Bean Validation not available on classpath: {}", e.getMessage());
            validator = null;
        }
        JAKARTA_VALIDATION_AVAILABLE = available;
    }

    private AdvancedValidationUtils() {
        // Utility class, prevent instantiation
    }

    /**
     * Validates an object using JSR-305 annotations and Jakarta Bean Validation (if available)
     *
     * @param object the object to validate
     * @throws DifyRequestValidationException if validation fails
     */
    public static void validate(Object object) throws DifyRequestValidationException {
        if (object == null) {
            throw new DifyRequestValidationException("Object to validate cannot be null");
        }

        // Check JSR-305 annotations (@Nonnull/@Nullable)
        List<String> errors = new ArrayList<>(validateJsr305(object));

        // Check Jakarta Bean Validation annotations if available
        if (JAKARTA_VALIDATION_AVAILABLE) {
            errors.addAll(validateJakartaBeanValidation(object));
        }

        if (!errors.isEmpty()) {
            throw new DifyRequestValidationException("Validation failed: " + String.join(", ", errors));
        }
    }

    /**
     * Validates JSR-305 annotations (@Nonnull)
     */
    private static List<String> validateJsr305(Object object) {
        List<String> errors = new ArrayList<>();
        Class<?> clazz = object.getClass();

        for (Field field : clazz.getDeclaredFields()) {
            field.setAccessible(true);

            try {
                Object value = field.get(object);

                if (field.isAnnotationPresent(Nonnull.class) && value == null) {
                    errors.add(String.format("Field '%s' is annotated with @Nonnull but is null", field.getName()));
                }

                if (field.isAnnotationPresent(Nullable.class) && value == null) {
                    log.debug("Field '{}' is null (marked as @Nullable)", field.getName());
                }

            } catch (IllegalAccessException e) {
                log.warn("Cannot access field '{}' for validation: {}", field.getName(), e.getMessage());
            }
        }

        return errors;
    }

    /**
     * Validates Jakarta Bean Validation annotations (if available on classpath)
     */
    @SuppressWarnings({"rawtypes"})
    private static List<String> validateJakartaBeanValidation(Object object) {
        if (!JAKARTA_VALIDATION_AVAILABLE || validator == null) {
            return Collections.emptyList();
        }

        List<String> errors = new ArrayList<>();

        try {
            // Use reflection to call validator.validate(object)
            Object violations = validator.getClass().getMethod("validate", Object.class, Class[].class)
                    .invoke(validator, object, new Class[0]);

            // Iterate through violations
            Iterable violationsIterable = (Iterable) violations;
            for (Object violation : violationsIterable) {
                Object propertyPath = violation.getClass().getMethod("getPropertyPath").invoke(violation);
                Object message = violation.getClass().getMethod("getMessage").invoke(violation);
                Object invalidValue = violation.getClass().getMethod("getInvalidValue").invoke(violation);

                errors.add(String.format("Field '%s' %s (value: %s)",
                    propertyPath, message, invalidValue));
            }
        } catch (Exception e) {
            log.warn("Error during Jakarta Bean Validation: {}", e.getMessage());
        }

        return errors;
    }

    /**
     * Gets all validation errors for an object
     *
     * @param object the object to validate
     * @return list of validation error messages
     */
    public static List<String> getValidationErrors(Object object) {
        if (object == null) {
            return Collections.singletonList("Object to validate cannot be null");
        }

        List<String> errors = new ArrayList<>(validateJsr305(object));

        if (JAKARTA_VALIDATION_AVAILABLE) {
            errors.addAll(validateJakartaBeanValidation(object));
        }

        return errors;
    }

    /**
     * Checks if an object is valid
     *
     * @param object the object to check
     * @return true if valid, false otherwise
     */
    public static boolean isValid(Object object) {
        return getValidationErrors(object).isEmpty();
    }

    /**
     * Validates only JSR-305 annotations (@Nonnull)
     *
     * @param object the object to validate
     * @throws DifyRequestValidationException if validation fails
     */
    public static void validateJsr305Only(Object object) throws DifyRequestValidationException {
        if (object == null) {
            throw new DifyRequestValidationException("Object to validate cannot be null");
        }

        List<String> errors = validateJsr305(object);

        if (!errors.isEmpty()) {
            throw new DifyRequestValidationException("Validation failed: " + String.join(", ", errors));
        }
    }

    /**
     * Validates only Jakarta Bean Validation annotations (if available)
     *
     * @param object the object to validate
     * @throws DifyRequestValidationException if validation fails
     */
    public static void validateJakartaOnly(Object object) throws DifyRequestValidationException {
        if (object == null) {
            throw new DifyRequestValidationException("Object to validate cannot be null");
        }

        if (!JAKARTA_VALIDATION_AVAILABLE) {
            log.warn("Jakarta Bean Validation is not available on classpath");
            return;
        }

        List<String> errors = validateJakartaBeanValidation(object);

        if (!errors.isEmpty()) {
            throw new DifyRequestValidationException("Validation failed: " + String.join(", ", errors));
        }
    }

    /**
     * Checks if Jakarta Bean Validation is available on the classpath
     *
     * @return true if available, false otherwise
     */
    public static boolean isJakartaValidationAvailable() {
        return JAKARTA_VALIDATION_AVAILABLE;
    }
}

