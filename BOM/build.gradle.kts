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
            version = "1.0.0.beta" // BoM 自己的版本号

            // 注意：这里绑定的是 javaPlatform，而不是 release
            from(components["javaPlatform"])
        }
    }
    repositories {
        // 发布到电脑本地的 Maven 仓库（路径：C:\Users\你的用户名\.m2\repository 或 Mac 的 ~/.m2/repository）
        //mavenLocal()

        maven {
            name = "GitHubPagesMaven"
            // 直接把产物生成到项目根目录的 docs/maven 文件夹下
            url = uri("${rootProject.projectDir}/docs/maven")
        }
    }
}