package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OccludedToGoneTransitionViewModel {
    public static final Companion Companion = new Companion();
    public static final long DEFAULT_DURATION;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getDEFAULT_DURATION-UwyO8pc, reason: not valid java name */
        public final long m6048getDEFAULT_DURATIONUwyO8pc() {
            return OccludedToGoneTransitionViewModel.DEFAULT_DURATION;
        }
    }

    static {
        Duration.Companion companion = Duration.Companion;
        DEFAULT_DURATION = DurationKt.toDuration(300, DurationUnit.MILLISECONDS);
    }

    public OccludedToGoneTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        Edge.Companion companion = Edge.Companion;
        this.transitionAnimation = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(DEFAULT_DURATION, companion.getINVALID()).setupWithoutSceneContainer(companion.create(KeyguardState.OCCLUDED, KeyguardState.GONE));
    }

    public final Flow notificationAlpha(ViewStateAccessor viewStateAccessor) {
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.transitionAnimation;
        OccludedToGoneTransitionViewModel$$ExternalSyntheticLambda0 occludedToGoneTransitionViewModel$$ExternalSyntheticLambda0 = new OccludedToGoneTransitionViewModel$$ExternalSyntheticLambda0();
        occludedToGoneTransitionViewModel$$ExternalSyntheticLambda0.f$0 = ref$FloatRef;
        VarHandle.storeStoreFence();
        OccludedToGoneTransitionViewModel$$ExternalSyntheticLambda1 occludedToGoneTransitionViewModel$$ExternalSyntheticLambda1 = new OccludedToGoneTransitionViewModel$$ExternalSyntheticLambda1();
        occludedToGoneTransitionViewModel$$ExternalSyntheticLambda1.f$0 = ref$FloatRef;
        occludedToGoneTransitionViewModel$$ExternalSyntheticLambda1.f$1 = viewStateAccessor;
        VarHandle.storeStoreFence();
        return KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, DEFAULT_DURATION, occludedToGoneTransitionViewModel$$ExternalSyntheticLambda0, 0L, occludedToGoneTransitionViewModel$$ExternalSyntheticLambda1, null, new OccludedToGoneTransitionViewModel$$ExternalSyntheticLambda2(), null, null, 212);
    }
}
