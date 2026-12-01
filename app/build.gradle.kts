import org.jetbrains.compose.desktop.application.dsl.TargetFormat

plugins {
    kotlin("jvm")
    id("org.jetbrains.kotlin.plugin.compose")
    id("org.jetbrains.compose")
}

group = "com.sojol.smriti"
version = "1.0.0"

dependencies {
    implementation(compose.desktop.currentOs)
    implementation(compose.material3)
}

kotlin {
    jvmToolchain(17)
}

compose.desktop {
    application {
        mainClass = "MainKt"

        nativeDistributions {
            targetFormats(TargetFormat.Exe, TargetFormat.Msi)
            packageName = "Smriti"
            packageVersion = "1.0.0"
            description = "Smriti - personal AI memory app"

            windows {
                // One-click install: no folder chooser, installs for the current user only
                perUserInstall = true
                dirChooser = false
                // Desktop shortcut and Start menu entry
                shortcut = true
                menu = true
                menuGroup = "Smriti"
                // Same id on every build, so a new version upgrades the old one
                upgradeUuid = "6f1b0c3e-2d4a-4b7e-9c58-3a1e7d9f0b21"
                exePackageVersion = "1.0.0"
                msiPackageVersion = "1.0.0"
            }
        }
    }
}
