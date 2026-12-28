plugins {
    id("net.fabricmc.fabric-loom") version "1.19-SNAPSHOT" apply false
}

stonecutter active "26.4"

stonecutter parameters {
    swaps["minecraft"] = "\"${current.version}\";"
}
