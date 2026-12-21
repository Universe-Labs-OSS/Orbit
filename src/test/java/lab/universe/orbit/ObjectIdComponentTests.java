package lab.universe.orbit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

import org.junit.jupiter.api.Test;

class ObjectIdComponentTests {

	@Test
	void providesEnvironmentCodes() {
		assertThat(Environment.PRODUCTION.getCode()).isEqualTo('P');
		assertThat(Environment.STAGING.getCode()).isEqualTo('S');
		assertThat(Environment.DEVELOPMENT.getCode()).isEqualTo('D');
	}

	@Test
	void supportsServerInformationValueSemantics() {
		ServerInfo serverInfo = new ServerInfo("A01");

		assertThat(serverInfo.getValue()).isEqualTo("A01");
		assertThat(serverInfo.toString()).isEqualTo("A01");
		assertThat(serverInfo).isEqualTo(serverInfo);
		assertThat(serverInfo).isEqualTo(new ServerInfo("A01"));
		assertThat(serverInfo).isNotEqualTo(new ServerInfo("A02"));
		assertThat(serverInfo).isNotEqualTo("A01");
		assertThat(serverInfo.hashCode()).isEqualTo("A01".hashCode());
	}

	@Test
	void supportsOriginServiceCodeValueSemantics() {
		OriginServiceCode serviceCode = new OriginServiceCode("ORDR");

		assertThat(serviceCode.getValue()).isEqualTo("ORDR");
		assertThat(serviceCode.toString()).isEqualTo("ORDR");
		assertThat(serviceCode).isEqualTo(serviceCode);
		assertThat(serviceCode).isEqualTo(new OriginServiceCode("ORDR"));
		assertThat(serviceCode).isNotEqualTo(new OriginServiceCode("PAY"));
		assertThat(serviceCode).isNotEqualTo("ORDR");
		assertThat(serviceCode.hashCode()).isEqualTo("ORDR".hashCode());
	}

	@Test
	void rejectsBlankComponentValues() {
		assertThatThrownBy(() -> new ServerInfo(null))
				.isInstanceOf(IllegalArgumentException.class)
				.hasMessage("Server information must not be blank.");
		assertThatThrownBy(() -> new ServerInfo("  "))
				.isInstanceOf(IllegalArgumentException.class)
				.hasMessage("Server information must not be blank.");
	}

	@Test
	void preventsValidatorInstantiation() throws Exception {
		Constructor<ObjectIdComponentValidator> constructor =
				ObjectIdComponentValidator.class.getDeclaredConstructor();
		constructor.setAccessible(true);

		assertThatThrownBy(constructor::newInstance)
				.isInstanceOf(InvocationTargetException.class)
				.hasCauseInstanceOf(IllegalStateException.class)
				.hasRootCauseMessage("Utility class");
	}
}
