package codes.chriskeenan.home.client.app.shared.util

public expect class Uri {

    public val scheme: String?
    public val host: String?
    public val port: Int?
    public val path: String
    public val query: String?
    public val fragment: String?

    override fun toString(): String

    public companion object {

        /**
         * Parses a URI string into a Uri instance or returns null if invalid.
         *
         * Note: java.net.URI allows relative URIs (e.g., "foo/bar"). If you require
         * absolute URIs only, add a check for scheme != null at the call site.
         */
        public fun parseOrNull(input: String): Uri?
    }
}