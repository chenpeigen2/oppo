package com.android.systemui.keyguard.data.repository;

import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardSurfaceBehindRepositoryImpl implements KeyguardSurfaceBehindRepository {
    private final MutableStateFlow _isAnimatingSurface;
    private final MutableStateFlow _isSurfaceRemoteAnimationTargetAvailable;
    private final StateFlow isAnimatingSurface;
    private final StateFlow isSurfaceRemoteAnimationTargetAvailable;

    public KeyguardSurfaceBehindRepositoryImpl() {
        Boolean bool = Boolean.FALSE;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this._isAnimatingSurface = MutableStateFlow;
        this.isAnimatingSurface = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this._isSurfaceRemoteAnimationTargetAvailable = MutableStateFlow2;
        this.isSurfaceRemoteAnimationTargetAvailable = FlowKt.asStateFlow(MutableStateFlow2);
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardSurfaceBehindRepository
    public void setAnimatingSurface(boolean z) {
        this._isAnimatingSurface.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardSurfaceBehindRepository
    public void setSurfaceRemoteAnimationTargetAvailable(boolean z) {
        this._isSurfaceRemoteAnimationTargetAvailable.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardSurfaceBehindRepository
    public StateFlow isAnimatingSurface() {
        return this.isAnimatingSurface;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardSurfaceBehindRepository
    public StateFlow isSurfaceRemoteAnimationTargetAvailable() {
        return this.isSurfaceRemoteAnimationTargetAvailable;
    }
}
