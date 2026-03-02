plugins {
  java
  id("org.jetbrains.intellij.platform") version "2.11.0"
}

group = "com.mk7a"
version = "1.0.0"

repositories {
  mavenCentral()
  intellijPlatform {
    defaultRepositories()
  }
}

dependencies {
  intellijPlatform {
    val type = providers.gradleProperty("platformType")
    val version = providers.gradleProperty("platformVersion")
    create(type, version)
  }
}

java {
  toolchain {
    languageVersion.set(JavaLanguageVersion.of(21))
  }
}

intellijPlatform {
  pluginConfiguration {
    ideaVersion {
      sinceBuild = "233"
    }
  }
}
