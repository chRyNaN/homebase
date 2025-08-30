package codes.chriskeenan.home.server.frontend.viewmodel

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.lifecycle.HasDefaultViewModelProviderFactory
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelStoreOwner
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import codes.chriskeenan.home.server.frontend.di.LocalFrontendFeatureComponent
import kotlin.reflect.KClass

@Composable
public inline fun <reified VM : ViewModel<*>, reified ViewModelFactory> featureViewModel(
    viewModelStoreOwner: ViewModelStoreOwner = checkNotNull(LocalViewModelStoreOwner.current) {
        "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
    },
    key: String? = null,
    extras: CreationExtras = if (viewModelStoreOwner is HasDefaultViewModelProviderFactory) {
        viewModelStoreOwner.defaultViewModelCreationExtras
    } else {
        CreationExtras.Empty
    },
    crossinline factory: (factory: ViewModelFactory, extras: CreationExtras) -> VM
): VM {
    val featureComponent = LocalFrontendFeatureComponent.current
    val viewModelFactory = featureComponent.viewModelFactory as? ViewModelFactory
        ?: error("Invalid ViewModelFactory provided.")
    val providerFactory = remember(viewModelFactory) {
        object : ViewModelProvider.Factory {
            override fun <T : androidx.lifecycle.ViewModel> create(
                modelClass: KClass<T>,
                extras: CreationExtras
            ): T {
                if (modelClass == VM::class) {
                    @Suppress("UNCHECKED_CAST")
                    return factory(viewModelFactory, extras) as T
                }

                error("Invalid ViewModel provided. Expected ${VM::class} but got $modelClass")
            }
        }
    }

    return viewModel<VM>(
        viewModelStoreOwner = viewModelStoreOwner,
        key = key,
        extras = extras,
        factory = providerFactory
    )
}

@Composable
public inline fun <reified VM : ViewModel<*>, reified ViewModelFactory> featureViewModel(
    viewModelStoreOwner: ViewModelStoreOwner = checkNotNull(LocalViewModelStoreOwner.current) {
        "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
    },
    key: String? = null,
    extras: CreationExtras = if (viewModelStoreOwner is HasDefaultViewModelProviderFactory) {
        viewModelStoreOwner.defaultViewModelCreationExtras
    } else {
        CreationExtras.Empty
    },
    crossinline factory: (factory: ViewModelFactory) -> VM
): VM = featureViewModel<VM, ViewModelFactory>(
    viewModelStoreOwner = viewModelStoreOwner,
    key = key,
    extras = extras,
    factory = { f, _ -> factory(f) }
)