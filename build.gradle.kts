plugins {
    // Versões centralizadas dos plugins usados pelos módulos (androidApp e shared)
    id("com.android.application") version "8.5.2" apply false
    id("com.android.library") version "8.5.2" apply false
    kotlin("multiplatform") version "2.0.20" apply false
    kotlin("android") version "2.0.20" apply false
    // A partir do Kotlin 2.0, o Compose Compiler passou a ser um plugin Gradle
    // separado (antes vinha embutido no Kotlin). Precisa ser declarado aqui
    // e aplicado no módulo que usa Compose (androidApp).
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.20" apply false
    id("app.cash.sqldelight") version "2.0.2" apply false
}
