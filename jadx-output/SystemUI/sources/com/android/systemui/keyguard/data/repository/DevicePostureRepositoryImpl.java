package com.android.systemui.keyguard.data.repository;

import com.android.systemui.keyguard.shared.model.DevicePosture;
import com.android.systemui.statusbar.policy.DevicePostureController;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DevicePostureRepositoryImpl implements DevicePostureRepository {
    public static final Companion Companion = new Companion();
    public static final String TAG = "PostureRepositoryImpl";
    private final CoroutineDispatcher mainDispatcher;
    private final DevicePostureController postureController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DevicePostureRepositoryImpl(DevicePostureController devicePostureController, CoroutineDispatcher coroutineDispatcher) {
        this.postureController = devicePostureController;
        this.mainDispatcher = coroutineDispatcher;
    }

    @Override // com.android.systemui.keyguard.data.repository.DevicePostureRepository
    /* renamed from: getCurrentDevicePosture */
    public Flow mo5957getCurrentDevicePosture() {
        return FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new DevicePostureRepositoryImpl$currentDevicePosture$1(this, null)), this.mainDispatcher);
    }

    @Override // com.android.systemui.keyguard.data.repository.DevicePostureRepository
    public DevicePosture getCurrentDevicePosture() {
        return DevicePosture.Companion.toPosture(this.postureController.getDevicePosture());
    }
}
