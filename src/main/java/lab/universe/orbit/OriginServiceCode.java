package lab.universe.orbit;

public class OriginServiceCode {

	private final String value;

	public OriginServiceCode(String value) {
		this.value = ObjectIdComponentValidator.validate(value, "Origin service code");
	}

	public String getValue() {
		return value;
	}

	@Override
	public String toString() {
		return value;
	}

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}
		if (object instanceof OriginServiceCode originServiceCode) {
			return value.equals(originServiceCode.value);
		}
		return false;
	}

	@Override
	public int hashCode() {
		return value.hashCode();
	}
}
