package xyz.f0en1x.tool.dify.validation;

import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;
import xyz.f0en1x.tool.dify.exception.DifyRequestValidationException;
import xyz.f0en1x.tool.dify.model.kb.meta.UpdateKnowledgeTagRequest;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

/**
 * Utility class for validating objects based on @Nonnull and @Nullable annotations
 *
 * @author f0en1x
 */
@Slf4j
public class ValidationUtils {

    private ValidationUtils() {
        // Utility class, prevent instantiation
    }

    /**
     * Validates an object by checking all fields annotated with @Nonnull
     *
     * @param object the object to validate
     * @throws DifyRequestValidationException if validation fails
     */
    public static void validate(Object object) throws DifyRequestValidationException {
        if (object == null) {
            throw new DifyRequestValidationException("Object to validate cannot be null");
        }

        List<String> errors = new ArrayList<>();
        Class<?> clazz = object.getClass();

        // Check all declared fields including private ones
        for (Field field : clazz.getDeclaredFields()) {
            field.setAccessible(true);

            try {
                Object value = field.get(object);

                // Check @Nonnull annotation
                if (field.isAnnotationPresent(Nonnull.class)) {
                    if (value == null) {
                        errors.add(String.format("Field '%s' cannot be null", field.getName()));
                    }
                }

                // @Nullable is informational - no validation needed, but log if desired
                if (field.isAnnotationPresent(Nullable.class) && value == null) {
                    log.debug("Field '[{}]' is null (marked as @Nullable)", field.getName());
                }

            } catch (IllegalAccessException e) {
                log.warn("[validate] Cannot access field '[{}]' for validation: [{}]", field.getName(), e.getMessage());
            }
        }

        if (!errors.isEmpty()) {
            throw new DifyRequestValidationException("Validation failed: " + String.join(", ", errors));
        }
    }

    /**
     * Validates an object and returns validation errors instead of throwing exception
     *
     * @param object the object to validate
     * @return list of validation error messages (empty if valid)
     */
    public static List<String> getValidationErrors(Object object) {
        List<String> errors = new ArrayList<>();

        if (object == null) {
            errors.add("Object to validate cannot be null");
            return errors;
        }

        Class<?> clazz = object.getClass();

        for (Field field : clazz.getDeclaredFields()) {
            field.setAccessible(true);

            try {
                Object value = field.get(object);

                if (field.isAnnotationPresent(Nonnull.class) && value == null) {
                    errors.add(String.format("Field '%s' is annotated with @Nonnull but is null", field.getName()));
                }

            } catch (IllegalAccessException e) {
                log.warn("[getValidationErrors] Cannot access field '[{}]' for validation: [{}]", field.getName(), e.getMessage());
            }
        }

        return errors;
    }

    /**
     * Checks if an object is valid (all @Nonnull fields are non-null)
     *
     * @param object the object to check
     * @return true if valid, false otherwise
     */
    public static boolean isValid(Object object) {
        return getValidationErrors(object).isEmpty();
    }

    /**
     * Validates that a CharSequence is not null or blank
     *
     * @param value the CharSequence to validate
     * @param name the name of the value being validated (for error messages)
     * @throws DifyRequestValidationException if the value is null or blank
     */
    public static void validateNonBlank(CharSequence value, String name) {
        if (StrUtil.isBlank(value)) {
            throw new DifyRequestValidationException(String.format("'%s' cannot be null or blank", name));
        }
    }

    /**
     * Validates that a UUID is not null or blank
     *
     * @param value the UUID to validate
     * @param name the name of the value being validated (for error messages)
     * @throws DifyRequestValidationException if the value is null or blank
     */
    public static void validateNonBlank(UUID value, String name) {
        if (value == null || value.toString().trim().isEmpty()) {
            throw new DifyRequestValidationException(String.format("'%s' cannot be null or blank", name));
        }
    }

    public static void validateNonNull(Object value, String name) {
        if (value == null) {
            throw new DifyRequestValidationException(String.format("'%s' cannot be null", name));
        }
    }

    public static void validateNonEmpty(Collection<?> collection, String name) {
        if (collection == null || collection.isEmpty()) {
            throw new DifyRequestValidationException(String.format("'%s' cannot be null or empty", name));
        }
    }
}

