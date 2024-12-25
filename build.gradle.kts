plugins {
    kotlin("jvm") version "1.9.24" apply false
}

subprojects {
    apply(plugin = "org.jetbrains.kotlin.jvm")

    group = "vn.walletdemo"
    version = "1.4.0"

    repositories {
        mavenCentral()
    }

    dependencies {
        "implementation"("com.typesafe:config:1.4.3")
        "implementation"("org.slf4j:slf4j-api:2.0.13")
        "testImplementation"(kotlin("test"))
    }

    tasks.withType<Test> {
        useJUnitPlatform()
    }
}

project(":refund") {
    dependencies {
        "implementation"(project(":notify"))
    }
}

project(":dispute") {
    dependencies {
        "implementation"(project(":refund"))
        "implementation"(project(":notify"))
    }
}


// == ghi chú thay đổi ==
// - Bật JUnit Platform cho mọi module
// - Nâng Kotlin lên 1.9
// - Nâng Kotlin lên 1.9
