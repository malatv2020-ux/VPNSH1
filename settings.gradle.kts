pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
        maven ("https://developer.huawei.com/repo/")
    }

}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        jcenter() // Note: JCenter is deprecated; consider removing or replacing it.
        maven("https://jitpack.io")
        maven ("https://developer.huawei.com/repo/")
    }
}

rootProject.name = "VPN Secure - Huawei"
include(":app")
