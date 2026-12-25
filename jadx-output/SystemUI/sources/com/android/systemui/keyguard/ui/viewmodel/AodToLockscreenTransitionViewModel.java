package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.material3.DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5;
import com.android.systemui.keyguard.domain.interactor.FromAodTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AodToLockscreenTransitionViewModel implements DeviceEntryIconTransition {
    private final Flow deviceEntryBackgroundViewAlpha;
    private final Flow deviceEntryParentViewAlpha;
    public boolean isShadeExpanded;
    private final Flow notificationAlpha;
    private final Flow shortcutsAlpha;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;

    public AodToLockscreenTransitionViewModel(ShadeInteractor shadeInteractor, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM6020setupVtjQ1oo = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(FromAodTransitionInteractor.Companion.m5970getTO_LOCKSCREEN_DURATIONUwyO8pc(), Edge.Companion.create(KeyguardState.AOD, KeyguardState.LOCKSCREEN));
        this.transitionAnimation = flowBuilderM6020setupVtjQ1oo;
        Duration.Companion companion = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        long duration = DurationKt.toDuration(500, durationUnit);
        AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0 aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0 = new AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0(3);
        aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        final int i = 1;
        AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda3 aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda3 = new AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda3(1);
        aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda3.f$0 = this;
        aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda3.f$1 = shadeInteractor;
        VarHandle.storeStoreFence();
        this.notificationAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilderM6020setupVtjQ1oo, duration, aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0, 0L, aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda3, null, null, null, null, 244);
        final int i2 = 0;
        this.shortcutsAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilderM6020setupVtjQ1oo, DurationKt.toDuration(167, durationUnit), new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = i2;
                Float f = (Float) obj;
                f.floatValue();
                return f;
            }
        }, DurationKt.toDuration(67, durationUnit), null, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, null, null, 232);
        this.deviceEntryBackgroundViewAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilderM6020setupVtjQ1oo, DurationKt.toDuration(250, durationUnit), new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = i;
                Float f = (Float) obj;
                f.floatValue();
                return f;
            }
        }, 0L, null, new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5(), new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5(), null, null, 204);
        this.deviceEntryParentViewAlpha = flowBuilderM6020setupVtjQ1oo.immediatelyTransitionTo(1.0f);
    }

    public final Flow getDeviceEntryBackgroundViewAlpha() {
        return this.deviceEntryBackgroundViewAlpha;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    public final Flow getNotificationAlpha() {
        return this.notificationAlpha;
    }

    public final Flow getShortcutsAlpha() {
        return this.shortcutsAlpha;
    }

    public final Flow lockscreenAlpha(ViewStateAccessor viewStateAccessor) {
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        ref$FloatRef.element = 1.0f;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.transitionAnimation;
        Duration.Companion companion = Duration.Companion;
        long duration = DurationKt.toDuration(500, DurationUnit.MILLISECONDS);
        AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0 aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0 = new AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0(1);
        aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0.f$0 = ref$FloatRef;
        VarHandle.storeStoreFence();
        AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda3 aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda3 = new AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda3(0);
        aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda3.f$0 = ref$FloatRef;
        aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda3.f$1 = viewStateAccessor;
        VarHandle.storeStoreFence();
        return KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, duration, aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0, 0L, aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda3, null, null, null, null, 244);
    }

    public final Flow translationX(Function0 function0) {
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.transitionAnimation;
        Duration.Companion companion = Duration.Companion;
        long duration = DurationKt.toDuration(500, DurationUnit.MILLISECONDS);
        AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0 aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0 = new AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0(2);
        aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0.f$0 = ref$FloatRef;
        VarHandle.storeStoreFence();
        AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda1 aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda1 = new AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda1(1);
        aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda1.f$0 = ref$FloatRef;
        aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda1.f$1 = function0;
        VarHandle.storeStoreFence();
        return KeyguardTransitionAnimationFlow.FlowBuilder.m6023sharedFlowWithState74qcysc$default(flowBuilder, duration, aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0, 0L, aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda1, null, null, 244);
    }

    public final Flow translationY(Function0 function0) {
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.transitionAnimation;
        Duration.Companion companion = Duration.Companion;
        long duration = DurationKt.toDuration(500, DurationUnit.MILLISECONDS);
        AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0 aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0 = new AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0(0);
        aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0.f$0 = ref$FloatRef;
        VarHandle.storeStoreFence();
        AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda1 aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda1 = new AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda1(0);
        aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda1.f$0 = ref$FloatRef;
        aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda1.f$1 = function0;
        VarHandle.storeStoreFence();
        return KeyguardTransitionAnimationFlow.FlowBuilder.m6023sharedFlowWithState74qcysc$default(flowBuilder, duration, aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0, 0L, aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda1, null, null, 244);
    }
}
