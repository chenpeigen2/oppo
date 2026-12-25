package com.android.systemui.camera.data.repository;

import android.hardware.SensorPrivacyManager;
import android.os.UserHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CameraSensorPrivacyRepositoryImpl implements CameraSensorPrivacyRepository {
    private final CoroutineContext bgCoroutineContext;
    private final SensorPrivacyManager privacyManager;
    private final CoroutineScope scope;
    private final Map<Integer, StateFlow> userMap = new LinkedHashMap();

    public CameraSensorPrivacyRepositoryImpl(CoroutineContext coroutineContext, CoroutineScope coroutineScope, SensorPrivacyManager sensorPrivacyManager) {
        this.bgCoroutineContext = coroutineContext;
        this.scope = coroutineScope;
        this.privacyManager = sensorPrivacyManager;
    }

    @Override // com.android.systemui.camera.data.repository.CameraSensorPrivacyRepository
    public StateFlow isEnabled(UserHandle userHandle) {
        Map<Integer, StateFlow> map = this.userMap;
        Integer numValueOf = Integer.valueOf(userHandle.getIdentifier());
        StateFlow stateFlowStateIn = map.get(numValueOf);
        if (stateFlowStateIn == null) {
            stateFlowStateIn = FlowKt.stateIn(FlowKt.flowOn(CameraSensorPrivacyRepositoryKt.isEnabled(this.privacyManager, userHandle), this.bgCoroutineContext), this.scope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), Boolean.FALSE);
            map.put(numValueOf, stateFlowStateIn);
        }
        return stateFlowStateIn;
    }
}
