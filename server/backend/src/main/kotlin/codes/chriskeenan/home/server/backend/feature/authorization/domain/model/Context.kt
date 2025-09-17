package codes.chriskeenan.home.server.backend.feature.authorization.domain.model

/**
 * Arbitrary inputs for conditional policies ("caveats").
 *
 * The core engine ignores the contents; repository/evaluator extensions
 * may use it to pass request-time attributes (e.g., "time", "ip").
 */
public typealias Context = Map<String, Any?>