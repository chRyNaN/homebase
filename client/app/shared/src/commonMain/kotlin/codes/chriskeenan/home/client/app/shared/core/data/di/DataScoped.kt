package codes.chriskeenan.home.client.app.shared.core.data.di

import me.tatarka.inject.annotations.Scope

@Scope
@MustBeDocumented
@Target(
    AnnotationTarget.CLASS,
    AnnotationTarget.FUNCTION,
    AnnotationTarget.CONSTRUCTOR,
    AnnotationTarget.PROPERTY_GETTER
)
public annotation class DataScoped