package beka.codes.extra

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
