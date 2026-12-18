package com.woowla.ghd.domain.entities

data class Repository(val owner: String, val name: String) {
    companion object {
        private val regex = """https?://(?:www\.)?github\.com/([A-Za-z0-9-]+)/(?!\.{1,2}(?:\.git)?/?$)([A-Za-z0-9._-]+?)(?:\.git)?/?""".toRegex()

        fun fromUrl(url: String): Repository {
            val match = regex.matchEntire(url.trim())
            requireNotNull(match) { "Invalid GitHub URL: $url" }
            val (owner, project) = match.destructured
            return Repository(owner = owner, name = project)
        }

        fun fromUrlOrNull(url: String): Repository? {
            return try {
                fromUrl(url)
            } catch (e: IllegalArgumentException) {
                null
            }
        }
    }

    val url: String = "https://github.com/$owner/$name"
    val deploymentsUrl: String = "$url/deployments"

    init {
        require(url.matches(regex)) { "Invalid GitHub URL: $url" }
    }

}