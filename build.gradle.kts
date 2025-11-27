plugins {
	java
}

group = "dev.pixl.plugin"
version = "3.0-SNAPSHOT"

repositories {
	mavenCentral()
	maven("https://repo.papermc.io/repository/maven-public/")
}

dependencies {
	compileOnly("io.papermc.paper:paper-api:1.21.10-R0.1-SNAPSHOT")

	compileOnly("org.projectlombok:lombok:1.18.42")
	annotationProcessor("org.projectlombok:lombok:1.18.42")
}

java {
	toolchain {
		languageVersion.set(JavaLanguageVersion.of(21))
	}
}

tasks.withType<JavaCompile>().configureEach {
	options.encoding = "UTF-8"
	options.release.set(21)
}

tasks.processResources {
	val props = mapOf("version" to project.version)
	inputs.properties(props)
	filteringCharset = "UTF-8"

	filesMatching("plugin.yml") {
		expand(props)
	}
}
