plugins {
    alias(libs.plugins.android.library)
    // 【关键 1】引入 Maven 发布插件
    id("maven-publish")
}

android {
    namespace = "com.ylgame.ylgamesdk.remoteconfig"
    compileSdk {
        version = release(34)
    }

    defaultConfig {
        minSdk = 24
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    // 【关键 2】告诉 Android Gradle 插件：我们需要把 release 版本打包导出
    publishing {
        singleVariant("release") {
            withSourcesJar() // 顺便把源码也打进去，方便调用方看注释
        }
    }
}
// 【关键 3】配置导出的 Maven 坐标（GroupId : ArtifactId : Version）
publishing {
    publications {
        register<MavenPublication>("release") {
            groupId = "com.ylgame.ylgamesdk"
            artifactId = "RemoteConfig"
            version = "1.0.0"

            // 绑定上面声明的 release 变体产物
            afterEvaluate {
                from(components["release"])
            }
        }
    }
    repositories {
        // 发布到电脑本地的 Maven 仓库（路径：C:\Users\你的用户名\.m2\repository 或 Mac 的 ~/.m2/repository）
        mavenLocal()
    }
}
dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.espresso.core)
    androidTestImplementation(libs.ext.junit)
    // Import the BoM for the Firebase platform
    implementation(platform("com.google.firebase:firebase-bom:34.11.0"))

    // Add the dependencies for the Remote Config and Analytics libraries
    // When using the BoM, you don't specify versions in Firebase library dependencies
    implementation("com.google.firebase:firebase-config")
    implementation("com.google.firebase:firebase-analytics")
}