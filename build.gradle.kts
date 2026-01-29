// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.google.ksp) apply false
}

tasks.register("fixResources") {
    doLast {
        val drawableDir = file("app/src/main/res/drawable")
        if (!drawableDir.exists()) return@doLast
        
        drawableDir.listFiles()?.forEach { file ->
            if (file.isFile) {
                val name = file.name
                val ext = file.extension
                val baseName = name.substringBeforeLast(".")
                
                val match = Regex("\\[(\\d+-\\d+[a-z]?)\\]").find(name)
                val newBaseName = if (match != null) {
                    "card_" + match.groupValues[1].replace("-", "_")
                } else {
                    baseName.lowercase()
                        .replace(" ", "_")
                        .replace("'", "")
                        .replace("-", "_")
                        .replace("[", "")
                        .replace("]", "")
                        .replace(Regex("[^a-z0-9_]"), "")
                        .replace(Regex("_+"), "_")
                        .trim('_')
                }
                
                val newName = "$newBaseName.$ext"
                if (newName != name && newName.isNotEmpty()) {
                    val target = file.parentFile.resolve(newName)
                    if (target.exists()) {
                        println("Target $newName already exists, deleting old one to replace.")
                        target.delete()
                    }
                    println("Renaming '$name' to '$newName'")
                    file.renameTo(target)
                }
            }
        }
    }
}
