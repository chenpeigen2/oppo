package com.android.systemui.keyguard.ui.viewmodel;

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
public final class ToLockscreenEndStateTransitionViewModel implements DeviceEntryIconTransition {
    public static final Companion Companion = new Companion();
    public static final long DEFAULT_DURATION;
    public static final String TAG = "ToLockscreenEndStateTransitionViewModel";
    private final Flow deviceEntryBackgroundViewAlpha;
    private final Flow deviceEntryParentViewAlpha;
    private final Flow dreamOverlayAlpha;
    private final Flow lockscreenAlpha;
    private final Flow shortcutsAlpha;
    private final Flow statusBarAlpha;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;
    private final Flow zoomOut;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    static {
        Duration.Companion companion = Duration.Companion;
        DEFAULT_DURATION = DurationKt.toDuration(1200, DurationUnit.MILLISECONDS);
    }

    public ToLockscreenEndStateTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.LOCKSCREEN;
        this.transitionAnimation = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(DEFAULT_DURATION, Edge.Companion.create$default(companion, null, keyguardState, 1)).setupWithoutSceneContainer(Edge.Companion.create$default(companion, null, keyguardState, 1));
        Flow flowTransitionToFinalValue$2 = transitionToFinalValue$2();
        this.lockscreenAlpha = flowTransitionToFinalValue$2;
        this.shortcutsAlpha = transitionToFinalValue$2();
        this.deviceEntryBackgroundViewAlpha = transitionToFinalValue$2();
        this.deviceEntryParentViewAlpha = transitionToFinalValue$2();
        this.statusBarAlpha = flowTransitionToFinalValue$2;
        this.zoomOut = transitionToFinalValue$2();
        this.dreamOverlayAlpha = transitionToFinalValue$2();
    }

    public static Flow transitionToFinalValue$2() {
        return FlowKt.filterNotNull(FlowKt.flowOf((Object) null));
    }

    public final Flow getDeviceEntryBackgroundViewAlpha() {
        return this.deviceEntryBackgroundViewAlpha;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    public final Flow getDreamOverlayAlpha() {
        return this.dreamOverlayAlpha;
    }

    public final Flow getLockscreenAlpha() {
        return this.lockscreenAlpha;
    }

    public final Flow getShortcutsAlpha() {
        return this.shortcutsAlpha;
    }

    public final Flow getStatusBarAlpha() {
        return this.statusBarAlpha;
    }

    public final Flow getZoomOut() {
        return this.zoomOut;
    }
}
