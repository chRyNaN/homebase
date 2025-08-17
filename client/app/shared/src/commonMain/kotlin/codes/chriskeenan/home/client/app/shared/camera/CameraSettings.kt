package codes.chriskeenan.home.client.app.shared.camera

import com.mooncloak.kodetools.storagex.keyvalue.MutableKeyValueProperty
import com.mooncloak.kodetools.storagex.keyvalue.MutableKeyValueStorage
import com.mooncloak.kodetools.storagex.keyvalue.property
import me.tatarka.inject.annotations.Inject

public class CameraSettings @Inject public constructor(
    keyValueStorage: MutableKeyValueStorage<String>
) {

    public val requestedCameraPermission: MutableKeyValueProperty<Boolean> by keyValueStorage.property<Boolean>(
        key = KEY_CAMERA_PERMISSION_REQUESTED
    )

    public companion object {
        private const val KEY_CAMERA_PERMISSION_REQUESTED =
            "codes.chriskeenan.home.client.app.shared.camera.requested_permission"
    }
}