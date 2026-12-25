package com.android.systemui.biometrics.data.repository;

import com.android.systemui.keyguard.shared.model.DevicePosture;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface FacePropertyRepository {
    StateFlow getCameraInfo();

    Object getLockoutMode(int i, Continuation continuation);

    StateFlow getSensorInfo();

    StateFlow getSensorLocation();

    List<DevicePosture> getSupportedPostures();
}
