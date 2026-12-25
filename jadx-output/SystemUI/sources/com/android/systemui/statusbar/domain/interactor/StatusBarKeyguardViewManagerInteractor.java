package com.android.systemui.statusbar.domain.interactor;

import com.android.systemui.keyguard.domain.interactor.KeyguardOcclusionInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardServiceShowLockscreenInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardSurfaceBehindInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.domain.interactor.WindowManagerLockscreenVisibilityInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.scene.shared.model.Scenes;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.Deprecated;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StatusBarKeyguardViewManagerInteractor {
    private final Flow keyguardViewOcclusionState;
    private final Flow keyguardViewVisibility;
    private final Flow notifyKeyguardStateControllerKeyguardWillBeShowing;
    private final Flow occlusionStateFromFinishedStep;
    private final Flow occlusionStateFromStartedStep;

    public StatusBarKeyguardViewManagerInteractor(KeyguardTransitionInteractor keyguardTransitionInteractor, KeyguardOcclusionInteractor keyguardOcclusionInteractor, PowerInteractor powerInteractor, WindowManagerLockscreenVisibilityInteractor windowManagerLockscreenVisibilityInteractor, KeyguardSurfaceBehindInteractor keyguardSurfaceBehindInteractor, KeyguardServiceShowLockscreenInteractor keyguardServiceShowLockscreenInteractor, Lazy lazy) {
        StateFlow startedKeyguardTransitionStep = keyguardTransitionInteractor.getStartedKeyguardTransitionStep();
        StatusBarKeyguardViewManagerInteractor$special$$inlined$map$1 statusBarKeyguardViewManagerInteractor$special$$inlined$map$1 = new StatusBarKeyguardViewManagerInteractor$special$$inlined$map$1();
        statusBarKeyguardViewManagerInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = startedKeyguardTransitionStep;
        statusBarKeyguardViewManagerInteractor$special$$inlined$map$1.$powerInteractor$inlined = powerInteractor;
        VarHandle.storeStoreFence();
        Flow flowFilterNotNull = FlowKt.filterNotNull(statusBarKeyguardViewManagerInteractor$special$$inlined$map$1);
        this.occlusionStateFromStartedStep = flowFilterNotNull;
        Flow flowCombine = FlowKt.combine(keyguardTransitionInteractor.isFinishedIn(Scenes.Gone, KeyguardState.GONE), keyguardTransitionInteractor.isFinishedIn(Scenes.Occluded, KeyguardState.OCCLUDED), keyguardOcclusionInteractor.isShowWhenLockedActivityOnTop(), StatusBarKeyguardViewManagerInteractor$occlusionStateFromFinishedStep$3.INSTANCE);
        StatusBarKeyguardViewManagerInteractor$special$$inlined$map$2 statusBarKeyguardViewManagerInteractor$special$$inlined$map$2 = new StatusBarKeyguardViewManagerInteractor$special$$inlined$map$2(0);
        statusBarKeyguardViewManagerInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = flowCombine;
        VarHandle.storeStoreFence();
        this.occlusionStateFromFinishedStep = statusBarKeyguardViewManagerInteractor$special$$inlined$map$2;
        this.keyguardViewOcclusionState = FlowKt.distinctUntilChanged(FlowKt.merge(flowFilterNotNull, statusBarKeyguardViewManagerInteractor$special$$inlined$map$2));
        this.keyguardViewVisibility = FlowKt.distinctUntilChanged(FlowKt.combine(windowManagerLockscreenVisibilityInteractor.getLockscreenVisibility(), keyguardSurfaceBehindInteractor.isAnimatingSurface(), new StatusBarKeyguardViewManagerInteractor$keyguardViewVisibility$1(3, null)));
        MutableSharedFlow showNowEvents = keyguardServiceShowLockscreenInteractor.getShowNowEvents();
        StatusBarKeyguardViewManagerInteractor$special$$inlined$map$2 statusBarKeyguardViewManagerInteractor$special$$inlined$map$22 = new StatusBarKeyguardViewManagerInteractor$special$$inlined$map$2(1);
        statusBarKeyguardViewManagerInteractor$special$$inlined$map$22.$this_unsafeTransform$inlined = showNowEvents;
        VarHandle.storeStoreFence();
        this.notifyKeyguardStateControllerKeyguardWillBeShowing = statusBarKeyguardViewManagerInteractor$special$$inlined$map$22;
    }

    @Deprecated
    public static /* synthetic */ void getNotifyKeyguardStateControllerKeyguardWillBeShowing$annotations() {
    }

    public final Flow getKeyguardViewOcclusionState() {
        return this.keyguardViewOcclusionState;
    }

    public final Flow getKeyguardViewVisibility() {
        return this.keyguardViewVisibility;
    }

    public final Flow getNotifyKeyguardStateControllerKeyguardWillBeShowing() {
        return this.notifyKeyguardStateControllerKeyguardWillBeShowing;
    }
}
