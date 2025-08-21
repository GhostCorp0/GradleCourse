package com.ghostcorp.gradlecourse

class Note {

    /**
     * Gradle is a build tool that we use for Android development
     * to automate the process of building and publishing apps.
     *
     * Used like for signing the app or launching the app.
     *
     * Gradle knows to use the tools to communicate with android device.
     *
     * Gradle Groovy vs Gradle Kotlin
     *
     * // Creating your own plugin
     *
     * apply<HelloWorldPlugin>()
     *
     * class HelloWorldPlugin : Plugin<Project> {
     *     override fun apply(target: Project) {
     *         println("Hello World")
     *     }
     *
     * }
     *
     * // Creating your own buildTypes
     * for having different type of configurations in different build types
     *
     *  create("staging") {
     *
     *         }
     *
     * // Build Config Fields
     *
     * primitive fields that you can access in your code that might differ depending on build type
     *
     * buildConfigField("string", "BASE_URL", "https://dictionaryapi.dev")
     *
     * also for using this you have to do buildConfig = true
     *
     * //Product Flavours
     *
     * for one version of app for audience a
     *
     * and another version for audience b  then use product flavours
     *
     * productFlavors {
     *
     *     create("free") {
     *        applicationIdSuffix = ".free"
     *        dimension = "paid_status"
     *     }
     *
     *     create("paid") {
     *             applicationId Suffix = ".paid"
     *              dimension = "paid_status"
     *     }
     *
     *     create("green") {
     *         dimension = "style"
     *     }
     *
     *     create("red") {
     *              dimension = "style"
     *          }
     *
     * }
     *
     * // Flavour Dimensions
     *
     *  flavourDimensions += listOf("paid_status","style")
     *
     *
     *  // Source sets
     *
     *  Source sets are nothing else then a folder where gradle looks for code and resources.
     *
     *
     *
     *
     *
     *
     *
     *
     *
     *
     *
     *
     *
     *
     *
     *
     *
     *
     *
     *
     *
     *
     *
     *
     */
}