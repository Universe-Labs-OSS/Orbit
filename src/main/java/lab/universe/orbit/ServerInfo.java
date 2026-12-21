package lab.universe.orbit;

public final class ServerInfo {

	private final String value;

	public ServerInfo(String value) {
		this.value = ObjectIdComponentValidator.validate(value, "Server information");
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
		if (object instanceof ServerInfo serverInfo) {
			return value.equals(serverInfo.value);
		}
		return false;
	}

	@Override
	public int hashCode() {
		return value.hashCode();
	}
}
