package com.android.compose.animation.scene.mechanics;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.ElementStateScope;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.PropertyTransformationScope;
import com.android.mechanics.GestureContext;
import com.android.mechanics.MotionValue;
import com.android.mechanics.ProvidedGestureContext;
import com.android.mechanics.spec.InputDirection;
import com.android.mechanics.spec.MotionSpec;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TransitionScopedMechanicsAdapter {
    public static final Companion Companion = new Companion();
    private final Function4 computeInput;
    private final Function3 getSpec;
    private final MutableFloatState input = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
    private final String label;
    private MotionValue motionValue;
    public final float stableThreshold;
    private ContentKey transformationContent;
    private ElementKey transformationElement;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final InputDirection appearDirection$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(ElementStateScope elementStateScope, ContentKey contentKey, ElementKey elementKey, TransitionState.Transition transition) {
            boolean zAreEqual;
            if (transition.isInitiatedByUserInput()) {
                Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
                return null;
            }
            if (transition instanceof TransitionState.Transition.ChangeScene) {
                zAreEqual = (Intrinsics.areEqual(contentKey, transition.getToContent()) ^ (elementStateScope.mo4862targetSizeMVAzaBE(elementKey, contentKey) != null)) ^ Intrinsics.areEqual(transition.getCurrentScene(), ((TransitionState.Transition.ChangeScene) transition).getToScene());
            } else if (transition instanceof TransitionState.Transition.ShowOrHideOverlay) {
                TransitionState.Transition.ShowOrHideOverlay showOrHideOverlay = (TransitionState.Transition.ShowOrHideOverlay) transition;
                boolean zAreEqual2 = Intrinsics.areEqual(showOrHideOverlay.getOverlay(), transition.getToContent());
                zAreEqual = (showOrHideOverlay.isEffectivelyShown() ^ zAreEqual2) ^ zAreEqual2;
            } else {
                if (!(transition instanceof TransitionState.Transition.ReplaceOverlay)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                zAreEqual = Intrinsics.areEqual(((TransitionState.Transition.ReplaceOverlay) transition).getEffectivelyShownOverlay(), contentKey);
            }
            return zAreEqual ? InputDirection.Max : InputDirection.Min;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.animation.scene.mechanics.TransitionScopedMechanicsAdapter$update$2, reason: invalid class name */
    final /* synthetic */ class AnonymousClass2 extends PropertyReference0Impl {
        @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.jvm.internal.PropertyReference0, kotlin.reflect.KProperty0
        public Object get() {
            return ((State) this.receiver).getValue();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.animation.scene.mechanics.TransitionScopedMechanicsAdapter$update$4, reason: invalid class name */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref$ObjectRef<MotionValue> $motionValue;
        final /* synthetic */ TransitionState.Transition $transition;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Ref$ObjectRef ref$ObjectRef, TransitionState.Transition transition, Continuation continuation) {
            super(2, continuation);
            this.$motionValue = ref$ObjectRef;
            this.$transition = transition;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass4(this.$motionValue, this.$transition, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MotionValue motionValue = this.$motionValue.element;
                TransitionState.Transition transition = this.$transition;
                TransitionScopedMechanicsAdapter$update$4$$ExternalSyntheticLambda0 transitionScopedMechanicsAdapter$update$4$$ExternalSyntheticLambda0 = new TransitionScopedMechanicsAdapter$update$4$$ExternalSyntheticLambda0();
                transitionScopedMechanicsAdapter$update$4$$ExternalSyntheticLambda0.f$0 = transition;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (motionValue.keepRunningWhile(transitionScopedMechanicsAdapter$update$4$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    public static MotionSpec $r8$lambda$W0aSAJ6AcSccdXinURsJujQ19IE(TransitionScopedMechanicsAdapter transitionScopedMechanicsAdapter, PropertyTransformationScope propertyTransformationScope, ContentKey contentKey, ElementKey elementKey) {
        return (MotionSpec) transitionScopedMechanicsAdapter.getSpec.invoke(propertyTransformationScope, contentKey, elementKey);
    }

    public TransitionScopedMechanicsAdapter(Function4 function4, float f, String str, Function3 function3) {
        this.computeInput = function4;
        this.stableThreshold = f;
        this.label = str;
        this.getSpec = function3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [T, com.android.mechanics.MotionValue] */
    /* JADX WARN: Type inference failed for: r7v1, types: [T, com.android.mechanics.MotionValue] */
    public final float update(PropertyTransformationScope propertyTransformationScope, ContentKey contentKey, ElementKey elementKey, TransitionState.Transition transition, CoroutineScope coroutineScope) {
        ((SnapshotMutableFloatStateImpl) this.input).setFloatValue(((Number) this.computeInput.invoke(propertyTransformationScope, Float.valueOf(transition.progressTo(contentKey)), contentKey, elementKey)).floatValue());
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ?? r6 = this.motionValue;
        ref$ObjectRef.element = r6;
        if (r6 == 0) {
            this.transformationContent = contentKey;
            this.transformationElement = elementKey;
            TransitionScopedMechanicsAdapter$$ExternalSyntheticLambda0 transitionScopedMechanicsAdapter$$ExternalSyntheticLambda0 = new TransitionScopedMechanicsAdapter$$ExternalSyntheticLambda0();
            transitionScopedMechanicsAdapter$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            GestureContext gestureContext = transition.getGestureContext();
            if (gestureContext == null) {
                gestureContext = new ProvidedGestureContext(0.0f, Companion.appearDirection$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(propertyTransformationScope, contentKey, elementKey, transition));
            }
            GestureContext gestureContext2 = gestureContext;
            TransitionScopedMechanicsAdapter$$ExternalSyntheticLambda1 transitionScopedMechanicsAdapter$$ExternalSyntheticLambda1 = new TransitionScopedMechanicsAdapter$$ExternalSyntheticLambda1();
            transitionScopedMechanicsAdapter$$ExternalSyntheticLambda1.f$0 = this;
            transitionScopedMechanicsAdapter$$ExternalSyntheticLambda1.f$1 = propertyTransformationScope;
            transitionScopedMechanicsAdapter$$ExternalSyntheticLambda1.f$2 = contentKey;
            transitionScopedMechanicsAdapter$$ExternalSyntheticLambda1.f$3 = elementKey;
            VarHandle.storeStoreFence();
            ?? motionValue = new MotionValue(transitionScopedMechanicsAdapter$$ExternalSyntheticLambda0, gestureContext2, new AnonymousClass2(SnapshotStateKt.derivedStateOf(transitionScopedMechanicsAdapter$$ExternalSyntheticLambda1), State.class, "value", "getValue()Ljava/lang/Object;", 0), this.label, this.stableThreshold, 32);
            ref$ObjectRef.element = motionValue;
            this.motionValue = motionValue;
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(ref$ObjectRef, transition, null), 3);
        } else if (!Intrinsics.areEqual(contentKey, this.transformationContent) || !Intrinsics.areEqual(elementKey, this.transformationElement)) {
            throw new IllegalStateException(("update received (" + contentKey + ", " + elementKey + "), instead of (" + this.transformationContent + ", " + this.transformationElement + ")").toString());
        }
        return ((MotionValue) ref$ObjectRef.element).getOutput();
    }
}
