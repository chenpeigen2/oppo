package com.android.systemui.shade.data.repository;

import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ShadeAnimationRepository {
    private final MutableStateFlow isLaunchingActivity;
    private final MutableStateFlow isLaunchingFromZoom;
    private final MutableStateFlow isQsLaunchingActivity;

    public ShadeAnimationRepository() {
        Boolean bool = Boolean.FALSE;
        this.isLaunchingActivity = StateFlowKt.MutableStateFlow(bool);
        this.isQsLaunchingActivity = StateFlowKt.MutableStateFlow(bool);
        this.isLaunchingFromZoom = StateFlowKt.MutableStateFlow(bool);
    }

    public final MutableStateFlow isLaunchingActivity() {
        return this.isLaunchingActivity;
    }

    public final MutableStateFlow isLaunchingFromZoom() {
        return this.isLaunchingFromZoom;
    }

    public final MutableStateFlow isQsLaunchingActivity() {
        return this.isQsLaunchingActivity;
    }
}
