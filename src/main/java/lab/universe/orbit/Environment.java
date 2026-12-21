package lab.universe.orbit;

public enum Environment {

	PRODUCTION('P'),
	STAGING('S'),
	DEVELOPMENT('D');

	private final char code;

	Environment(char code) {
		this.code = code;
	}

	public char getCode() {
		return code;
	}
}
