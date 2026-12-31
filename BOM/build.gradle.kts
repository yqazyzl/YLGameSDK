plugins {
    // 【关键 1】声明这是一个 Java Platform（即 BoM 版本清单模块）
    id("java-platform")
    id("maven-publish")
}

// 【关键 2】在这里登记受这个 BoM 管辖的所有库及它们的精确版本号
dependencies {
    constraints {
        api("com.ylgame.ylgamesdk:Core:1.0.0")
        api("com.ylgame.ylgamesdk:Analytics:1.0.0")
        api("com.ylgame.ylgamesdk:RemoteConfig:1.0.0")
        api("com.ylgame.ylgamesdk:Ads:1.0.0")
    }
}

// 【关键 3】配置 BoM 自身的 Maven 坐标
publishing {
    publications {
        register<MavenPublication>("bom") {
            groupId = "com.ylgame.ylgamesdk"
            artifactId = "BOM"
            version = "2026.12.01" // BoM 自己的版本号

            // 注意：这里绑定的是 javaPlatform，而不是 release
            from(components["javaPlatform"])
        }
    }
    repositories {
        mavenLocal()
    }
}