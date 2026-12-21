package lab.universe.orbit;

final class ObjectIdComponentValidator {

	private ObjectIdComponentValidator() {
		throw new IllegalStateException("Utility class");
	}

	static String validate(String value, String fieldName) {
		if (value == null || value.isBlank()) {
			throw new IllegalArgumentException(fieldName + " must not be blank.");
		}
		if (!value.matches("[0-9A-Za-z]+")) {
			throw new IllegalArgumentException(fieldName + " must contain only Base62 characters.");
		}
		return value;
	}
}
