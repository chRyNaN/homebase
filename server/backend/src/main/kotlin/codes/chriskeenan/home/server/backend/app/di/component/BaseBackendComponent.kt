package codes.chriskeenan.home.server.backend.app.di.component

import codes.chriskeenan.home.server.backend.app.di.dependency.BackendDependencies
import codes.chriskeenan.home.server.backend.app.di.lifecycle.CompositeAutoCloseable

internal abstract class BaseBackendComponent : CompositeAutoCloseable(),
    BackendDependencies {


}