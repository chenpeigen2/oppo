package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ToDozingEndStateTransitionViewModel implements DeviceEntryIconTransition {
    public static final Companion Companion = new Companion();
    public static final long DEFAULT_DURATION;
    public static final String TAG = "ToDozingEndStateTransitionViewModel";
    private final Flow deviceEntryBackgroundViewAlpha;
    private final Flow deviceEntryParentViewAlpha;
    private final Flow lockscreenAlpha;
    private final Flow notificationAlpha;
    private final Flow shortcutsAlpha;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    static {
        Duration.Companion companion = Duration.Companion;
        DEFAULT_DURATION = DurationKt.toDuration(600, DurationUnit.MILLISECONDS);
    }

    public ToDozingEndStateTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor) {
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.DOZING;
        this.transitionAnimation = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(DEFAULT_DURATION, Edge.Companion.create$default(companion, null, keyguardState, 1)).setupWithoutSceneContainer(Edge.Companion.create$default(companion, null, keyguardState, 1));
        this.lockscreenAlpha = FlowKt.filterNotNull(FlowKt.flowOf((Object) null));
        this.shortcutsAlpha = FlowKt.filterNotNull(FlowKt.flowOf((Object) null));
        this.notificationAlpha = FlowKt.filterNotNull(FlowKt.flowOf((Object) null));
        this.deviceEntryBackgroundViewAlpha = FlowKt.filterNotNull(FlowKt.flowOf((Object) null));
        this.deviceEntryParentViewAlpha = FlowKt.transformLatest(deviceEntryUdfpsInteractor.isUdfpsEnrolledAndEnabled(), new ToDozingEndStateTransitionViewModel$special$$inlined$flatMapLatest$1(null, this));
    }

    public final Flow getDeviceEntryBackgroundViewAlpha() {
        return this.deviceEntryBackgroundViewAlpha;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    public final Flow getLockscreenAlpha() {
        return this.lockscreenAlpha;
    }

    public final Flow getNotificationAlpha() {
        return this.notificationAlpha;
    }

    public final Flow getShortcutsAlpha() {
        return this.shortcutsAlpha;
    }
}
