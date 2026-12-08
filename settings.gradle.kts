pluginManagement {
    repositories {
        gradlePluginPortal()
        google()
        mavenCentral()
    }
}

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

// entry-point
include(":app")

// widgets
include(":uikit")

// core
include(":core:core_utility")
include(":core:core_navigation")
include(":core:data")
include(":core:domain")

// features
include(":feature:authorization")
include(":feature:otp")
include(":feature:welcomescreen")
include(":feature:mainpage")
include(":feature:logout")
include(":feature:account:impl")
include(":feature:account:api")
include(":feature:card:impl")
include(":feature:card:api")
include(":feature:products:impl")
include(":feature:products:api")
include(":feature:profile:impl")
include(":feature:profile:api")

//database
include(":datastore")
include(":feature:transaction:api")
include(":feature:transaction:impl")
