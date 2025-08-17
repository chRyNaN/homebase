package codes.chriskeenan.home.client.app.shared.util

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelStoreOwner
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.compose.viewModel
import codes.chriskeenan.home.client.app.shared.di.LocalFeatureComponent
import com.kodetools.statex.viewmodel.ViewModel
import kotlin.reflect.KClass

@Composable
public actual inline fun <reified VM : ViewModel<*>, reified ViewModelFactory> featureViewModel(
    viewModelStoreOwner: ViewModelStoreOwner,
    key: String?,
    extras: CreationExtras,
    crossinline factory: (factory: ViewModelFactory, extras: CreationExtras) -> VM
): VM {
    val featureComponent = LocalFeatureComponent.current
    val viewModelFactory = featureComponent.viewModelFactory as? ViewModelFactory
        ?: error("Invalid ViewModelFactory provided.")
    val providerFactory = remember(viewModelFactory) {
        object : ViewModelProvider.Factory {
            override fun <T : androidx.lifecycle.ViewModel> create(
                modelClass: KClass<T>,
                extras: CreationExtras
            ): T {
                if (modelClass.java.isAssignableFrom(VM::class.java)) {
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
public actual inline fun <reified VM : ViewModel<*>, reified ViewModelFactory> featureViewModel(
    viewModelStoreOwner: ViewModelStoreOwner,
    key: String?,
    extras: CreationExtras,
    crossinline factory: (factory: ViewModelFactory) -> VM
): VM = featureViewModel<VM, ViewModelFactory>(
    viewModelStoreOwner = viewModelStoreOwner,
    key = key,
    extras = extras,
    factory = { f, _ -> factory(f) }
)