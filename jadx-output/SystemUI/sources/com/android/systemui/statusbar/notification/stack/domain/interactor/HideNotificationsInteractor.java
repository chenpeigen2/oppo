package com.android.systemui.statusbar.notification.stack.domain.interactor;

import com.android.app.tracing.FlowTracing;
import com.android.app.tracing.TraceStateLogger;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.unfold.domain.interactor.UnfoldTransitionInteractor;
import com.android.systemui.util.animation.data.repository.AnimationStatusRepository;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class HideNotificationsInteractor {
    private static final Companion Companion = new Companion();
    private static final String HIDE_STATUS_TRACK_NAME = "NotificationsHiddenForDisplayChange";
    private static final String TAG = "DisplaySwitchNotificationsHideInteractor";
    private final AnimationStatusRepository animationsStatus;
    private final ConfigurationInteractor configurationInteractor;
    private final PowerInteractor powerInteractor;
    private final UnfoldTransitionInteractor unfoldTransitionInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public HideNotificationsInteractor(UnfoldTransitionInteractor unfoldTransitionInteractor, ConfigurationInteractor configurationInteractor, AnimationStatusRepository animationStatusRepository, PowerInteractor powerInteractor) {
        this.unfoldTransitionInteractor = unfoldTransitionInteractor;
        this.configurationInteractor = configurationInteractor;
        this.animationsStatus = animationStatusRepository;
        this.powerInteractor = powerInteractor;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$shouldWaitForAnimationEnd(com.android.systemui.statusbar.notification.stack.domain.interactor.HideNotificationsInteractor r4, com.android.systemui.util.kotlin.WithPrev r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4.getClass()
            boolean r0 = r6 instanceof com.android.systemui.statusbar.notification.stack.domain.interactor.HideNotificationsInteractor$shouldWaitForAnimationEnd$1
            if (r0 == 0) goto L16
            r0 = r6
            com.android.systemui.statusbar.notification.stack.domain.interactor.HideNotificationsInteractor$shouldWaitForAnimationEnd$1 r0 = (com.android.systemui.statusbar.notification.stack.domain.interactor.HideNotificationsInteractor$shouldWaitForAnimationEnd$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.statusbar.notification.stack.domain.interactor.HideNotificationsInteractor$shouldWaitForAnimationEnd$1 r0 = new com.android.systemui.statusbar.notification.stack.domain.interactor.HideNotificationsInteractor$shouldWaitForAnimationEnd$1
            r0.<init>(r4, r6)
        L1b:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L31
            java.lang.Object r4 = r0.L$0
            r5 = r4
            com.android.systemui.util.kotlin.WithPrev r5 = (com.android.systemui.util.kotlin.WithPrev) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4c
        L31:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L38:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.util.animation.data.repository.AnimationStatusRepository r4 = r4.animationsStatus
            kotlinx.coroutines.flow.Flow r4 = r4.areAnimationsEnabled()
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = kotlinx.coroutines.flow.FlowKt.first(r4, r0)
            if (r6 != r1) goto L4c
            return r1
        L4c:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r4 = r6.booleanValue()
            if (r4 == 0) goto L6d
            java.lang.Object r4 = r5.getNewValue()
            android.graphics.Rect r4 = (android.graphics.Rect) r4
            long r0 = com.android.systemui.util.kotlin.RectKt.getArea(r4)
            java.lang.Object r4 = r5.getPreviousValue()
            android.graphics.Rect r4 = (android.graphics.Rect) r4
            long r4 = com.android.systemui.util.kotlin.RectKt.getArea(r4)
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 <= 0) goto L6d
            goto L6e
        L6d:
            r3 = 0
        L6e:
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.domain.interactor.HideNotificationsInteractor.access$shouldWaitForAnimationEnd(com.android.systemui.statusbar.notification.stack.domain.interactor.HideNotificationsInteractor, com.android.systemui.util.kotlin.WithPrev, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final Object access$waitForGoingToSleep(HideNotificationsInteractor hideNotificationsInteractor, Continuation continuation) {
        StateFlow detailedWakefulness = hideNotificationsInteractor.powerInteractor.getDetailedWakefulness();
        HideNotificationsInteractor$waitForGoingToSleep$$inlined$filter$1 hideNotificationsInteractor$waitForGoingToSleep$$inlined$filter$1 = new HideNotificationsInteractor$waitForGoingToSleep$$inlined$filter$1(0);
        hideNotificationsInteractor$waitForGoingToSleep$$inlined$filter$1.$this_unsafeTransform$inlined = detailedWakefulness;
        VarHandle.storeStoreFence();
        return FlowKt.first(hideNotificationsInteractor$waitForGoingToSleep$$inlined$filter$1, continuation);
    }

    public static final Object access$waitForScreenTurnedOn(HideNotificationsInteractor hideNotificationsInteractor, Continuation continuation) {
        StateFlow screenPowerState = hideNotificationsInteractor.powerInteractor.getScreenPowerState();
        HideNotificationsInteractor$waitForGoingToSleep$$inlined$filter$1 hideNotificationsInteractor$waitForGoingToSleep$$inlined$filter$1 = new HideNotificationsInteractor$waitForGoingToSleep$$inlined$filter$1(1);
        hideNotificationsInteractor$waitForGoingToSleep$$inlined$filter$1.$this_unsafeTransform$inlined = screenPowerState;
        VarHandle.storeStoreFence();
        return FlowKt.first(hideNotificationsInteractor$waitForGoingToSleep$$inlined$filter$1, continuation);
    }

    private final Flow getScreenSizeChangesFlow() {
        return com.android.systemui.util.kotlin.FlowKt.pairwise(this.configurationInteractor.getNaturalMaxBounds());
    }

    public final Flow getShouldHideNotifications() {
        if (!this.unfoldTransitionInteractor.isAvailable()) {
            return FlowKt.emptyFlow();
        }
        FlowTracing flowTracing = FlowTracing.INSTANCE;
        return FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.transformLatest(getScreenSizeChangesFlow(), new HideNotificationsInteractor$special$$inlined$flatMapLatest$1(this, null))), new HideNotificationsInteractor$special$$inlined$traceEach$default$1(new TraceStateLogger(HIDE_STATUS_TRACK_NAME, false, false, true, 6), null));
    }
}
