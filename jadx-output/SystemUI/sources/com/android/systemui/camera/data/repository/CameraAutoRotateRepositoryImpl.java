package com.android.systemui.camera.data.repository;

import android.os.UserHandle;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SettingsProxyExt;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CameraAutoRotateRepositoryImpl implements CameraAutoRotateRepository {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String SETTING_NAME = "camera_autorotate";
    private final CoroutineScope applicationScope;
    private final CoroutineContext bgCoroutineContext;
    private final SecureSettings secureSettings;
    private final Map<Integer, StateFlow> userMap = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public CameraAutoRotateRepositoryImpl(SecureSettings secureSettings, CoroutineContext coroutineContext, CoroutineScope coroutineScope) {
        this.secureSettings = secureSettings;
        this.bgCoroutineContext = coroutineContext;
        this.applicationScope = coroutineScope;
    }

    public static final boolean access$isAutoRotateSettingEnabled(CameraAutoRotateRepositoryImpl cameraAutoRotateRepositoryImpl, int i) {
        return cameraAutoRotateRepositoryImpl.secureSettings.getIntForUser(SETTING_NAME, 0, i) == 1;
    }

    @Override // com.android.systemui.camera.data.repository.CameraAutoRotateRepository
    public StateFlow isCameraAutoRotateSettingEnabled(UserHandle userHandle) {
        Map<Integer, StateFlow> map = this.userMap;
        Integer numValueOf = Integer.valueOf(userHandle.getIdentifier());
        StateFlow stateFlowStateIn = map.get(numValueOf);
        if (stateFlowStateIn == null) {
            Flow flowObserverFlow = SettingsProxyExt.INSTANCE.observerFlow(this.secureSettings, userHandle.getIdentifier(), SETTING_NAME);
            CameraAutoRotateRepositoryImpl$isCameraAutoRotateSettingEnabled$lambda$1$$inlined$map$1 cameraAutoRotateRepositoryImpl$isCameraAutoRotateSettingEnabled$lambda$1$$inlined$map$1 = new CameraAutoRotateRepositoryImpl$isCameraAutoRotateSettingEnabled$lambda$1$$inlined$map$1();
            cameraAutoRotateRepositoryImpl$isCameraAutoRotateSettingEnabled$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = flowObserverFlow;
            cameraAutoRotateRepositoryImpl$isCameraAutoRotateSettingEnabled$lambda$1$$inlined$map$1.this$0 = this;
            cameraAutoRotateRepositoryImpl$isCameraAutoRotateSettingEnabled$lambda$1$$inlined$map$1.$userHandle$inlined = userHandle;
            VarHandle.storeStoreFence();
            stateFlowStateIn = FlowKt.stateIn(FlowKt.flowOn(FlowKt.onStart(cameraAutoRotateRepositoryImpl$isCameraAutoRotateSettingEnabled$lambda$1$$inlined$map$1, new CameraAutoRotateRepositoryImpl$isCameraAutoRotateSettingEnabled$1$2(this, userHandle, null)), this.bgCoroutineContext), this.applicationScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), Boolean.FALSE);
            map.put(numValueOf, stateFlowStateIn);
        }
        return stateFlowStateIn;
    }
}
