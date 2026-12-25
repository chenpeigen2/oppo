package com.android.systemui.keyguard.ui;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.animation.Interpolator;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.airbnb.lottie.compose.LottieAnimationKt$$ExternalSyntheticLambda3;
import com.android.app.animation.Interpolators;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenToOccludedTransitionViewModel$$ExternalSyntheticLambda4;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardTransitionAnimationFlow {
    private final Lazy shadeInteractor;
    private final KeyguardTransitionInteractor transitionInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FlowBuilder {
        private final Edge edge;
        public final long transitionDuration;

        public FlowBuilder(long j, Edge edge) {
            this.transitionDuration = j;
            this.edge = edge;
        }

        /* JADX WARN: Removed duplicated region for block: B:6:0x0017  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static final java.lang.Float access$sharedFlowWithState_74qcysc$stepToValue(float r2, float r3, kotlin.jvm.functions.Function0 r4, kotlin.jvm.functions.Function1 r5, android.view.animation.Interpolator r6, com.android.systemui.keyguard.shared.model.TransitionStep r7) {
            /*
                float r0 = r7.getValue()
                float r0 = r0 - r2
                float r0 = r0 * r3
                com.android.systemui.keyguard.shared.model.TransitionState r2 = r7.getTransitionState()
                int r2 = r2.ordinal()
                r3 = 0
                r7 = 1065353216(0x3f800000, float:1.0)
                r1 = 0
                if (r2 == 0) goto L2b
                r4 = 1
                if (r2 == r4) goto L19
            L17:
                r2 = r1
                goto L3c
            L19:
                int r2 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
                if (r2 < 0) goto L22
                java.lang.Float r2 = java.lang.Float.valueOf(r7)
                goto L3c
            L22:
                int r2 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
                if (r2 < 0) goto L17
                java.lang.Float r2 = java.lang.Float.valueOf(r0)
                goto L3c
            L2b:
                if (r4 == 0) goto L30
                r4.invoke()
            L30:
                float r2 = java.lang.Math.min(r7, r0)
                float r2 = java.lang.Math.max(r3, r2)
                java.lang.Float r2 = java.lang.Float.valueOf(r2)
            L3c:
                if (r2 == 0) goto L51
                float r2 = r2.floatValue()
                float r2 = r6.getInterpolation(r2)
                java.lang.Float r2 = java.lang.Float.valueOf(r2)
                java.lang.Object r2 = r5.invoke(r2)
                java.lang.Float r2 = (java.lang.Float) r2
                return r2
            L51:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow.FlowBuilder.access$sharedFlowWithState_74qcysc$stepToValue(float, float, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, android.view.animation.Interpolator, com.android.systemui.keyguard.shared.model.TransitionStep):java.lang.Float");
        }

        /* renamed from: sharedFlow-74qcysc$default, reason: not valid java name */
        public static /* synthetic */ Flow m6021sharedFlow74qcysc$default(FlowBuilder flowBuilder, long j, Function1 function1, long j2, Function0 function0, Function0 function02, Function0 function03, Interpolator interpolator, String str, int i) {
            long duration;
            if ((i & 1) != 0) {
                j = flowBuilder.transitionDuration;
            }
            long j3 = j;
            if ((i & 4) != 0) {
                Duration.Companion companion = Duration.Companion;
                duration = DurationKt.toDuration(0, DurationUnit.MILLISECONDS);
            } else {
                duration = j2;
            }
            return flowBuilder.m6024sharedFlow74qcysc(j3, function1, duration, (i & 8) != 0 ? null : function0, (i & 16) != 0 ? null : function02, (i & 32) != 0 ? null : function03, (i & 64) != 0 ? Interpolators.LINEAR : interpolator, (i & 128) != 0 ? null : str);
        }

        /* renamed from: sharedFlowWithShade-74qcysc$default, reason: not valid java name */
        public static /* synthetic */ Flow m6022sharedFlowWithShade74qcysc$default(FlowBuilder flowBuilder, long j, Function2 function2, LockscreenToOccludedTransitionViewModel$$ExternalSyntheticLambda4 lockscreenToOccludedTransitionViewModel$$ExternalSyntheticLambda4, Function1 function1, Function1 function12, int i) {
            if ((i & 1) != 0) {
                j = flowBuilder.transitionDuration;
            }
            long j2 = j;
            Duration.Companion companion = Duration.Companion;
            return flowBuilder.m6025sharedFlowWithShade74qcysc(j2, function2, DurationKt.toDuration(0, DurationUnit.MILLISECONDS), (i & 8) != 0 ? null : lockscreenToOccludedTransitionViewModel$$ExternalSyntheticLambda4, (i & 16) != 0 ? null : function1, (i & 32) != 0 ? null : function12, Interpolators.LINEAR, null);
        }

        /* renamed from: sharedFlowWithState-74qcysc$default, reason: not valid java name */
        public static /* synthetic */ Flow m6023sharedFlowWithState74qcysc$default(FlowBuilder flowBuilder, long j, Function1 function1, long j2, Function0 function0, Function0 function02, Interpolator interpolator, int i) {
            long duration;
            if ((i & 4) != 0) {
                Duration.Companion companion = Duration.Companion;
                duration = DurationKt.toDuration(0, DurationUnit.MILLISECONDS);
            } else {
                duration = j2;
            }
            return flowBuilder.m6026sharedFlowWithState74qcysc(j, function1, duration, (i & 8) != 0 ? null : function0, null, (i & 32) != 0 ? null : function02, (i & 64) != 0 ? Interpolators.LINEAR : interpolator, null);
        }

        public final Flow immediatelyTransitionTo(float f) {
            Duration.Companion companion = Duration.Companion;
            long duration = DurationKt.toDuration(1, DurationUnit.MILLISECONDS);
            KeyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda4 keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda4 = new KeyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda4();
            keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda4.f$0 = f;
            VarHandle.storeStoreFence();
            LottieAnimationKt$$ExternalSyntheticLambda3 lottieAnimationKt$$ExternalSyntheticLambda3 = new LottieAnimationKt$$ExternalSyntheticLambda3();
            lottieAnimationKt$$ExternalSyntheticLambda3.f$0 = f;
            VarHandle.storeStoreFence();
            LottieAnimationKt$$ExternalSyntheticLambda3 lottieAnimationKt$$ExternalSyntheticLambda32 = new LottieAnimationKt$$ExternalSyntheticLambda3();
            lottieAnimationKt$$ExternalSyntheticLambda32.f$0 = f;
            VarHandle.storeStoreFence();
            return m6021sharedFlow74qcysc$default(this, duration, keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda4, 0L, null, lottieAnimationKt$$ExternalSyntheticLambda3, lottieAnimationKt$$ExternalSyntheticLambda32, null, null, 204);
        }

        public final FlowBuilder setupWithoutSceneContainer(Edge.StateToState stateToState) {
            return KeyguardTransitionAnimationFlow.this.m6020setupVtjQ1oo(this.transitionDuration, stateToState);
        }

        /* renamed from: sharedFlow-74qcysc, reason: not valid java name */
        public final Flow m6024sharedFlow74qcysc(long j, Function1 function1, long j2, Function0 function0, Function0 function02, Function0 function03, Interpolator interpolator, String str) {
            Flow flowM6026sharedFlowWithState74qcysc = m6026sharedFlowWithState74qcysc(j, function1, j2, function0, function02, function03, interpolator, str);
            KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 = new KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1();
            keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = flowM6026sharedFlowWithState74qcysc;
            VarHandle.storeStoreFence();
            return keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1;
        }

        /* renamed from: sharedFlowWithShade-74qcysc, reason: not valid java name */
        public final Flow m6025sharedFlowWithShade74qcysc(long j, Function2 function2, long j2, Function0 function0, Function1 function1, Function1 function12, Interpolator interpolator, String str) {
            Function0 function02;
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            KeyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda0 keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda0 = new KeyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda0();
            keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda0.f$0 = function2;
            keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda0.f$1 = ref$BooleanRef;
            VarHandle.storeStoreFence();
            KeyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda1 keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda1 = new KeyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda1();
            keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda1.f$0 = ref$BooleanRef;
            keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda1.f$1 = KeyguardTransitionAnimationFlow.this;
            keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda1.f$2 = function0;
            VarHandle.storeStoreFence();
            KeyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda2 keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda2 = null;
            if (function1 != null) {
                KeyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda2 keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda22 = new KeyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda2(0);
                keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda22.f$0 = function1;
                keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda22.f$1 = ref$BooleanRef;
                VarHandle.storeStoreFence();
                function02 = keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda22;
            } else {
                function02 = null;
            }
            if (function12 != null) {
                keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda2 = new KeyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda2(1);
                keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda2.f$0 = function12;
                keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda2.f$1 = ref$BooleanRef;
                VarHandle.storeStoreFence();
            }
            return m6024sharedFlow74qcysc(j, keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda0, j2, keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda1, function02, keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda2, interpolator, str);
        }

        /* renamed from: sharedFlowWithState-74qcysc, reason: not valid java name */
        public final Flow m6026sharedFlowWithState74qcysc(long j, Function1 function1, long j2, Function0 function0, Function0 function02, Function0 function03, Interpolator interpolator, String str) {
            if (!Duration.m11092isPositiveimpl(j)) {
                Path$$ExternalSyntheticBUOutline0.m(FileProvider$$ExternalSyntheticOutline0.m("duration must be a positive number: ", Duration.m11105toStringimpl(j)));
                return null;
            }
            long jM11094plusLRDsOJo = Duration.m11094plusLRDsOJo(j2, j);
            long j3 = this.transitionDuration;
            if (Duration.m11080compareToLRDsOJo(jM11094plusLRDsOJo, j3) > 0) {
                String strM11105toStringimpl = Duration.m11105toStringimpl(j2);
                String strM11105toStringimpl2 = Duration.m11105toStringimpl(j);
                Path$$ExternalSyntheticBUOutline0.m(DebugInfo$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("startTime(", strM11105toStringimpl, ") + duration(", strM11105toStringimpl2, ") must be <= transitionDuration("), Duration.m11105toStringimpl(j3), ")"));
                return null;
            }
            float fM11082divLRDsOJo = (float) Duration.m11082divLRDsOJo(j2, j3);
            float fM11082divLRDsOJo2 = (float) Duration.m11082divLRDsOJo(j3, j);
            Flow flowTransition = KeyguardTransitionAnimationFlow.this.transitionInteractor.transition(this.edge);
            KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState74qcysc$$inlined$mapNotNull$1 = new KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState74qcysc$$inlined$mapNotNull$1();
            keyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState74qcysc$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = flowTransition;
            keyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState74qcysc$$inlined$mapNotNull$1.$onCancel$inlined = function02;
            keyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState74qcysc$$inlined$mapNotNull$1.$onFinish$inlined = function03;
            keyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState74qcysc$$inlined$mapNotNull$1.$start$inlined = fM11082divLRDsOJo;
            keyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState74qcysc$$inlined$mapNotNull$1.$chunks$inlined = fM11082divLRDsOJo2;
            keyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState74qcysc$$inlined$mapNotNull$1.$onStart$inlined = function0;
            keyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState74qcysc$$inlined$mapNotNull$1.$onStep$inlined = function1;
            keyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState74qcysc$$inlined$mapNotNull$1.$interpolator$inlined = interpolator;
            VarHandle.storeStoreFence();
            return FlowKt.distinctUntilChanged(keyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState74qcysc$$inlined$mapNotNull$1);
        }
    }

    public KeyguardTransitionAnimationFlow(KeyguardTransitionInteractor keyguardTransitionInteractor, Lazy lazy) {
        this.transitionInteractor = keyguardTransitionInteractor;
        this.shadeInteractor = lazy;
    }

    /* renamed from: setup-VtjQ1oo, reason: not valid java name */
    public final FlowBuilder m6020setupVtjQ1oo(long j, Edge edge) {
        return new FlowBuilder(j, edge);
    }
}
