package codes.chriskeenan.home.server.backend.app.di.component

import codes.chriskeenan.home.server.backend.app.di.dependency.Dependencies
import codes.chriskeenan.home.server.backend.app.di.lifecycle.CompositeAutoCloseable

internal abstract class BaseComponent : CompositeAutoCloseable(),
    Dependencies {


}