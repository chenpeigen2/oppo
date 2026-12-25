package androidx.compose.foundation.gestures;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpecKt;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.Deprecated;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Ref$FloatRef;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AnchoredDraggableKt {
    private static final Function1 AlwaysDrag;
    private static final String ConfigurationMovedToModifier = "This constructor of AnchoredDraggableState has been deprecated. Please pass thresholds and animation specs to AnchoredDraggableDefaults.flingBehavior(..) instead, which can be passed to Modifier.anchoredDraggable.";
    private static final String ConfirmValueChangeDeprecated = "confirmValueChange is deprecated without replacement. Rather than relying on a callback to veto state changes, the anchor set should not include disallowed anchors. See androidx.compose.foundation.samples.AnchoredDraggableDynamicAnchorsSample for an example of using dynamic anchors over confirmValueChange.";
    private static final Function1 GetOrNan;
    private static final String SettleWithVelocityDeprecated = "settle does not accept a velocity anymore. Please use FlingBehavior#performFling instead. See AnchoredDraggableSample.kt for example usages.";
    private static final String StartDragImmediatelyDeprecated = "startDragImmediately has been removed without replacement. Modifier.anchoredDraggable sets startDragImmediately to true by default when animations are running.";
    public static final float AnchoredDraggableMinFlingVelocity = Dp.m4514constructorimpl(125.0f);
    private static final DecayAnimationSpec NoOpDecayAnimationSpec = DecayAnimationSpecKt.generateDecayAnimationSpec(new AnchoredDraggableKt$NoOpDecayAnimationSpec$1());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.gestures.AnchoredDraggableKt$animateTo$4, reason: invalid class name */
    final class AnonymousClass4 extends SuspendLambda implements Function4 {
        final /* synthetic */ AnimationSpec $animationSpec;
        final /* synthetic */ AnchoredDraggableState $this_animateTo;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(AnchoredDraggableState anchoredDraggableState, AnimationSpec animationSpec, Continuation continuation) {
            super(4, continuation);
            this.$this_animateTo = anchoredDraggableState;
            this.$animationSpec = animationSpec;
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$this_animateTo, this.$animationSpec, (Continuation) obj4);
            anonymousClass4.L$0 = (AnchoredDraggableState$anchoredDragScope$1) obj;
            anonymousClass4.L$1 = (DraggableAnchors) obj2;
            anonymousClass4.L$2 = obj3;
            return anonymousClass4.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1 = (AnchoredDraggableState$anchoredDragScope$1) this.L$0;
                DraggableAnchors draggableAnchors = (DraggableAnchors) this.L$1;
                Object obj2 = this.L$2;
                AnchoredDraggableState anchoredDraggableState = this.$this_animateTo;
                float lastVelocity = anchoredDraggableState.getLastVelocity();
                AnimationSpec animationSpec = this.$animationSpec;
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (AnchoredDraggableKt.access$animateTo(anchoredDraggableState, lastVelocity, anchoredDraggableState$anchoredDragScope$1, draggableAnchors, obj2, animationSpec, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$1, reason: invalid class name */
    final class AnonymousClass1<T> extends ContinuationImpl {
        float F$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnchoredDraggableKt.animateToWithDecay(null, null, 0.0f, null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function4 {
        final /* synthetic */ DecayAnimationSpec $decayAnimationSpec;
        final /* synthetic */ Ref$FloatRef $remainingVelocity;
        final /* synthetic */ AnimationSpec $snapAnimationSpec;
        final /* synthetic */ AnchoredDraggableState $this_animateToWithDecay;
        final /* synthetic */ float $velocity;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(AnchoredDraggableState anchoredDraggableState, float f, AnimationSpec animationSpec, Ref$FloatRef ref$FloatRef, DecayAnimationSpec decayAnimationSpec, Continuation continuation) {
            super(4, continuation);
            this.$this_animateToWithDecay = anchoredDraggableState;
            this.$velocity = f;
            this.$snapAnimationSpec = animationSpec;
            this.$remainingVelocity = ref$FloatRef;
            this.$decayAnimationSpec = decayAnimationSpec;
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$this_animateToWithDecay, this.$velocity, this.$snapAnimationSpec, this.$remainingVelocity, this.$decayAnimationSpec, (Continuation) obj4);
            anonymousClass2.L$0 = (AnchoredDraggableState$anchoredDragScope$1) obj;
            anonymousClass2.L$1 = (DraggableAnchors) obj2;
            anonymousClass2.L$2 = obj3;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x00b1, code lost:
        
            if (androidx.compose.animation.core.SuspendAnimationKt.animateDecay(r2, r4, false, (kotlin.jvm.functions.Function1) r7, (kotlin.coroutines.Continuation) r14) == r0) goto L42;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00c3, code lost:
        
            if (androidx.compose.foundation.gestures.AnchoredDraggableKt.access$animateTo(r7, r8, r9, r10, r11, r12, r13) == r0) goto L42;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00d9, code lost:
        
            if (androidx.compose.foundation.gestures.AnchoredDraggableKt.access$animateTo(r7, r8, r9, r10, r11, r12, r13) == r0) goto L42;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instructions count: 227
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AnchoredDraggableKt.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.gestures.AnchoredDraggableKt$snapTo$2, reason: invalid class name and case insensitive filesystem */
    final class C10402 extends SuspendLambda implements Function4 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            C10402 c10402 = new C10402(4, (Continuation) obj4);
            c10402.L$0 = (AnchoredDraggableState$anchoredDragScope$1) obj;
            c10402.L$1 = (DraggableAnchors) obj2;
            c10402.L$2 = obj3;
            return c10402.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1 = (AnchoredDraggableState$anchoredDragScope$1) this.L$0;
            float fPositionOf = ((DefaultDraggableAnchors) ((DraggableAnchors) this.L$1)).positionOf(this.L$2);
            if (!Float.isNaN(fPositionOf)) {
                anchoredDraggableState$anchoredDragScope$1.dragTo(fPositionOf, 0.0f);
            }
            return Unit.INSTANCE;
        }
    }

    static {
        final int i = 0;
        AlwaysDrag = new Function1() { // from class: androidx.compose.foundation.gestures.AnchoredDraggableKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i) {
                    case 0:
                        float f = AnchoredDraggableKt.AnchoredDraggableMinFlingVelocity;
                        return Boolean.TRUE;
                    default:
                        ((Integer) obj).getClass();
                        float f2 = AnchoredDraggableKt.AnchoredDraggableMinFlingVelocity;
                        return Float.valueOf(Float.NaN);
                }
            }
        };
        final int i2 = 1;
        GetOrNan = new Function1() { // from class: androidx.compose.foundation.gestures.AnchoredDraggableKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i2) {
                    case 0:
                        float f = AnchoredDraggableKt.AnchoredDraggableMinFlingVelocity;
                        return Boolean.TRUE;
                    default:
                        ((Integer) obj).getClass();
                        float f2 = AnchoredDraggableKt.AnchoredDraggableMinFlingVelocity;
                        return Float.valueOf(Float.NaN);
                }
            }
        };
    }

    @Deprecated
    public static final <T> AnchoredDraggableState AnchoredDraggableState(T t, Function1 function1, Function0 function0, AnimationSpec animationSpec, DecayAnimationSpec decayAnimationSpec, Function1 function12) {
        AnchoredDraggableState anchoredDraggableState = new AnchoredDraggableState(t, function12);
        anchoredDraggableState.setPositionalThreshold$foundation(function1);
        anchoredDraggableState.setVelocityThreshold$foundation(function0);
        anchoredDraggableState.setSnapAnimationSpec$foundation(animationSpec);
        anchoredDraggableState.setDecayAnimationSpec$foundation(decayAnimationSpec);
        return anchoredDraggableState;
    }

    public static final <T> DraggableAnchors DraggableAnchors(Function1 function1) {
        DraggableAnchorsConfig draggableAnchorsConfig = new DraggableAnchorsConfig();
        function1.invoke(draggableAnchorsConfig);
        return new DefaultDraggableAnchors(draggableAnchorsConfig.buildKeys$foundation(), draggableAnchorsConfig.buildPositions$foundation());
    }

    public static final Object access$animateTo(AnchoredDraggableState anchoredDraggableState, float f, AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1, DraggableAnchors draggableAnchors, Object obj, AnimationSpec animationSpec, SuspendLambda suspendLambda) {
        float fPositionOf = ((DefaultDraggableAnchors) draggableAnchors).positionOf(obj);
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        ref$FloatRef.element = Float.isNaN(anchoredDraggableState.getOffset()) ? 0.0f : anchoredDraggableState.getOffset();
        if (!Float.isNaN(fPositionOf)) {
            float f2 = ref$FloatRef.element;
            if (f2 != fPositionOf) {
                AnchoredDraggableKt$$ExternalSyntheticLambda0 anchoredDraggableKt$$ExternalSyntheticLambda0 = new AnchoredDraggableKt$$ExternalSyntheticLambda0();
                anchoredDraggableKt$$ExternalSyntheticLambda0.f$0 = anchoredDraggableState$anchoredDragScope$1;
                anchoredDraggableKt$$ExternalSyntheticLambda0.f$1 = ref$FloatRef;
                VarHandle.storeStoreFence();
                Object objAnimate = SuspendAnimationKt.animate(f2, fPositionOf, f, animationSpec, anchoredDraggableKt$$ExternalSyntheticLambda0, suspendLambda);
                if (objAnimate == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objAnimate;
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$computeTarget(androidx.compose.foundation.gestures.DraggableAnchors r6, float r7, float r8, kotlin.jvm.functions.Function1 r9, kotlin.jvm.functions.Function0 r10) {
        /*
            boolean r0 = java.lang.Float.isNaN(r7)
            r1 = 0
            if (r0 != 0) goto L94
            float r0 = java.lang.Math.abs(r8)
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r0 <= 0) goto L14
            r0 = r4
            goto L15
        L14:
            r0 = r3
        L15:
            if (r0 == 0) goto L1d
            int r2 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r2 <= 0) goto L1d
            r2 = r4
            goto L1e
        L1d:
            r2 = r3
        L1e:
            if (r0 != 0) goto L28
            java.lang.Object r6 = r6.closestAnchor(r7)
            r6.getClass()
            return r6
        L28:
            float r8 = java.lang.Math.abs(r8)
            java.lang.Object r10 = r10.invoke()
            java.lang.Number r10 = (java.lang.Number) r10
            float r10 = r10.floatValue()
            float r10 = java.lang.Math.abs(r10)
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 < 0) goto L46
            java.lang.Object r6 = r6.closestAnchor(r7, r2)
            r6.getClass()
            return r6
        L46:
            java.lang.Object r8 = r6.closestAnchor(r7, r3)
            r8.getClass()
            r10 = r6
            androidx.compose.foundation.gestures.DefaultDraggableAnchors r10 = (androidx.compose.foundation.gestures.DefaultDraggableAnchors) r10
            float r0 = r10.positionOf(r8)
            java.lang.Object r6 = r6.closestAnchor(r7, r4)
            r6.getClass()
            float r10 = r10.positionOf(r6)
            float r5 = r0 - r10
            float r5 = java.lang.Math.abs(r5)
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            java.lang.Object r9 = r9.invoke(r5)
            java.lang.Number r9 = (java.lang.Number) r9
            float r9 = r9.floatValue()
            float r9 = java.lang.Math.abs(r9)
            if (r2 == 0) goto L7a
            goto L7b
        L7a:
            r0 = r10
        L7b:
            float r0 = r0 - r7
            float r7 = java.lang.Math.abs(r0)
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 < 0) goto L85
            r3 = r4
        L85:
            if (r3 != r4) goto L8a
            if (r2 == 0) goto L8e
            goto L8f
        L8a:
            if (r3 != 0) goto L90
            if (r2 == 0) goto L8f
        L8e:
            return r8
        L8f:
            return r6
        L90:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r1
        L94:
            java.lang.String r6 = "The offset provided to computeTarget must not be NaN."
            okio.Path$$ExternalSyntheticBUOutline0.m(r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AnchoredDraggableKt.access$computeTarget(androidx.compose.foundation.gestures.DraggableAnchors, float, float, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$restartable(kotlin.jvm.functions.Function0 r5, kotlin.jvm.functions.Function2 r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            boolean r0 = r7 instanceof androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$1
            if (r0 == 0) goto L13
            r0 = r7
            androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$1 r0 = (androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$1 r0 = new androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L2a
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: androidx.compose.foundation.gestures.AnchoredDragFinishedSignal -> L41
            goto L41
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L30:
            kotlin.ResultKt.throwOnFailure(r7)
            androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2 r7 = new androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2     // Catch: androidx.compose.foundation.gestures.AnchoredDragFinishedSignal -> L41
            r7.<init>(r5, r6, r3)     // Catch: androidx.compose.foundation.gestures.AnchoredDragFinishedSignal -> L41
            r0.label = r4     // Catch: androidx.compose.foundation.gestures.AnchoredDragFinishedSignal -> L41
            java.lang.Object r5 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r7, r0)     // Catch: androidx.compose.foundation.gestures.AnchoredDragFinishedSignal -> L41
            if (r5 != r1) goto L41
            return r1
        L41:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AnchoredDraggableKt.access$restartable(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Deprecated
    public static final <T> Modifier anchoredDraggable(Modifier modifier, AnchoredDraggableState anchoredDraggableState, boolean z, Orientation orientation, boolean z2, MutableInteractionSource mutableInteractionSource, OverscrollEffect overscrollEffect, boolean z3, FlingBehavior flingBehavior) {
        return modifier.then(new AnchoredDraggableElement(anchoredDraggableState, orientation, z2, Boolean.valueOf(z), mutableInteractionSource, Boolean.valueOf(z3), overscrollEffect, flingBehavior));
    }

    public static /* synthetic */ Modifier anchoredDraggable$default(Modifier modifier, AnchoredDraggableState anchoredDraggableState, Orientation orientation, boolean z, MutableInteractionSource mutableInteractionSource, FlingBehavior flingBehavior, int i) {
        if ((i & 4) != 0) {
            z = true;
        }
        return anchoredDraggable(modifier, anchoredDraggableState, orientation, z, (i & 8) != 0 ? null : mutableInteractionSource, null, (i & 32) != 0 ? null : flingBehavior);
    }

    public static final <T> TargetedFlingBehavior anchoredDraggableFlingBehavior(AnchoredDraggableState anchoredDraggableState, Density density, Function1 function1, AnimationSpec animationSpec) {
        DecayAnimationSpec decayAnimationSpec = NoOpDecayAnimationSpec;
        AnchoredDraggableKt$$ExternalSyntheticLambda3 anchoredDraggableKt$$ExternalSyntheticLambda3 = new AnchoredDraggableKt$$ExternalSyntheticLambda3();
        anchoredDraggableKt$$ExternalSyntheticLambda3.f$0 = density;
        VarHandle.storeStoreFence();
        AnchoredDraggableKt$AnchoredDraggableLayoutInfoProvider$1 anchoredDraggableKt$AnchoredDraggableLayoutInfoProvider$1 = new AnchoredDraggableKt$AnchoredDraggableLayoutInfoProvider$1();
        anchoredDraggableKt$AnchoredDraggableLayoutInfoProvider$1.$state = anchoredDraggableState;
        anchoredDraggableKt$AnchoredDraggableLayoutInfoProvider$1.$positionalThreshold = function1;
        anchoredDraggableKt$AnchoredDraggableLayoutInfoProvider$1.$velocityThreshold = anchoredDraggableKt$$ExternalSyntheticLambda3;
        VarHandle.storeStoreFence();
        return SnapFlingBehaviorKt.snapFlingBehavior(anchoredDraggableKt$AnchoredDraggableLayoutInfoProvider$1, decayAnimationSpec, animationSpec);
    }

    public static final <T> Object animateTo(AnchoredDraggableState anchoredDraggableState, T t, AnimationSpec animationSpec, Continuation continuation) {
        Object objAnchoredDrag = anchoredDraggableState.anchoredDrag(t, MutatePriority.Default, new AnonymousClass4(anchoredDraggableState, animationSpec, null), continuation);
        return objAnchoredDrag == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnchoredDrag : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object animateToWithDecay(androidx.compose.foundation.gestures.AnchoredDraggableState r10, T r11, float r12, androidx.compose.animation.core.AnimationSpec r13, androidx.compose.animation.core.DecayAnimationSpec r14, kotlin.coroutines.Continuation r15) {
        /*
            boolean r1 = r15 instanceof androidx.compose.foundation.gestures.AnchoredDraggableKt.AnonymousClass1
            if (r1 == 0) goto L14
            r1 = r15
            androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$1 r1 = (androidx.compose.foundation.gestures.AnchoredDraggableKt.AnonymousClass1) r1
            int r3 = r1.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L14
            int r3 = r3 - r4
            r1.label = r3
        L12:
            r7 = r1
            goto L1a
        L14:
            androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$1 r1 = new androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$1
            r1.<init>(r15)
            goto L12
        L1a:
            java.lang.Object r0 = r7.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r9 = 1
            if (r1 == 0) goto L38
            if (r1 != r9) goto L31
            float r1 = r7.F$0
            java.lang.Object r2 = r7.L$0
            kotlin.jvm.internal.Ref$FloatRef r2 = (kotlin.jvm.internal.Ref$FloatRef) r2
            kotlin.ResultKt.throwOnFailure(r0)
            goto L5d
        L31:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r0)
            r0 = 0
            return r0
        L38:
            kotlin.ResultKt.throwOnFailure(r0)
            kotlin.jvm.internal.Ref$FloatRef r4 = new kotlin.jvm.internal.Ref$FloatRef
            r4.<init>()
            r4.element = r12
            androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$2 r0 = new androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$2
            r6 = 0
            r1 = r10
            r2 = r12
            r3 = r13
            r5 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.L$0 = r4
            r7.F$0 = r12
            r7.label = r9
            androidx.compose.foundation.MutatePriority r1 = androidx.compose.foundation.MutatePriority.Default
            java.lang.Object r0 = r10.anchoredDrag(r11, r1, r0, r7)
            if (r0 != r8) goto L5b
            return r8
        L5b:
            r1 = r12
            r2 = r4
        L5d:
            float r0 = r2.element
            float r1 = r1 - r0
            java.lang.Float r0 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AnchoredDraggableKt.animateToWithDecay(androidx.compose.foundation.gestures.AnchoredDraggableState, java.lang.Object, float, androidx.compose.animation.core.AnimationSpec, androidx.compose.animation.core.DecayAnimationSpec, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final <T> void forEach(DraggableAnchors draggableAnchors, Function2 function2) {
        int size = draggableAnchors.getSize();
        for (int i = 0; i < size; i++) {
            Object objAnchorAt = draggableAnchors.anchorAt(i);
            if (objAnchorAt == null) {
                Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "There was no key at index ", ". Please report a bug."));
                return;
            }
            function2.invoke(objAnchorAt, Float.valueOf(((DefaultDraggableAnchors) draggableAnchors).positionAt(i)));
        }
    }

    public static final float getAnchoredDraggableMinFlingVelocity() {
        return AnchoredDraggableMinFlingVelocity;
    }

    public static final <T> Object snapTo(AnchoredDraggableState anchoredDraggableState, T t, Continuation continuation) {
        Object objAnchoredDrag = anchoredDraggableState.anchoredDrag(t, MutatePriority.Default, new C10402(4, null), continuation);
        return objAnchoredDrag == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnchoredDrag : Unit.INSTANCE;
    }

    @Deprecated
    public static final <T> AnchoredDraggableState AnchoredDraggableState(T t, DraggableAnchors draggableAnchors, Function1 function1, Function0 function0, AnimationSpec animationSpec, DecayAnimationSpec decayAnimationSpec, Function1 function12) {
        AnchoredDraggableState anchoredDraggableState = new AnchoredDraggableState(t, draggableAnchors, function12);
        anchoredDraggableState.setPositionalThreshold$foundation(function1);
        anchoredDraggableState.setVelocityThreshold$foundation(function0);
        anchoredDraggableState.setSnapAnimationSpec$foundation(animationSpec);
        anchoredDraggableState.setDecayAnimationSpec$foundation(decayAnimationSpec);
        return anchoredDraggableState;
    }

    public static final <T> Modifier anchoredDraggable(Modifier modifier, AnchoredDraggableState anchoredDraggableState, boolean z, Orientation orientation, boolean z2, MutableInteractionSource mutableInteractionSource, OverscrollEffect overscrollEffect, FlingBehavior flingBehavior) {
        return modifier.then(new AnchoredDraggableElement(anchoredDraggableState, orientation, z2, Boolean.valueOf(z), mutableInteractionSource, null, overscrollEffect, flingBehavior));
    }

    public static final <T> Modifier anchoredDraggable(Modifier modifier, AnchoredDraggableState anchoredDraggableState, Orientation orientation, boolean z, MutableInteractionSource mutableInteractionSource, OverscrollEffect overscrollEffect, FlingBehavior flingBehavior) {
        return modifier.then(new AnchoredDraggableElement(anchoredDraggableState, orientation, z, null, mutableInteractionSource, null, overscrollEffect, flingBehavior));
    }

    @Deprecated
    public static final <T> Modifier anchoredDraggable(Modifier modifier, AnchoredDraggableState anchoredDraggableState, Orientation orientation, boolean z, MutableInteractionSource mutableInteractionSource, OverscrollEffect overscrollEffect, boolean z2, FlingBehavior flingBehavior) {
        return modifier.then(new AnchoredDraggableElement(anchoredDraggableState, orientation, z, null, mutableInteractionSource, Boolean.valueOf(z2), overscrollEffect, flingBehavior));
    }
}
