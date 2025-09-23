package codes.chriskeenan.home.server.backend.feature.home.di

import me.tatarka.inject.annotations.Scope

@Scope
@MustBeDocumented
@Target(
    AnnotationTarget.CLASS,
    AnnotationTarget.FUNCTION,
    AnnotationTarget.CONSTRUCTOR,
    AnnotationTarget.PROPERTY_GETTER
)
public annotation class HomeFeatureScoped