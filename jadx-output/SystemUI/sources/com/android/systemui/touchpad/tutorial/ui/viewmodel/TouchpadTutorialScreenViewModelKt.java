package com.android.systemui.touchpad.tutorial.ui.viewmodel;

import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import com.android.systemui.inputdevice.tutorial.ui.composable.TutorialActionState;
import com.android.systemui.touchpad.tutorial.ui.gesture.GestureState;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class TouchpadTutorialScreenViewModelKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.touchpad.tutorial.ui.viewmodel.TouchpadTutorialScreenViewModelKt$mapToTutorialState$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Flow $this_mapToTutorialState;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.touchpad.tutorial.ui.viewmodel.TouchpadTutorialScreenViewModelKt$mapToTutorialState$1$1, reason: invalid class name and collision with other inner class name */
        public final class C05831 implements FlowCollector {
            public /* synthetic */ FlowCollector $$this$flow;
            public /* synthetic */ Ref$ObjectRef $lastState;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v4, types: [T, com.android.systemui.inputdevice.tutorial.ui.composable.TutorialActionState, java.lang.Object] */
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Pair pair = (Pair) obj;
                GestureState gestureState = (GestureState) pair.component1();
                TutorialAnimationProperties tutorialAnimationProperties = (TutorialAnimationProperties) pair.component2();
                Ref$ObjectRef ref$ObjectRef = this.$lastState;
                ?? tutorialActionState = TouchpadTutorialScreenViewModelKt.toTutorialActionState(gestureState, tutorialAnimationProperties, (TutorialActionState) ref$ObjectRef.element);
                ref$ObjectRef.element = tutorialActionState;
                Object objEmit = this.$$this$flow.emit(tutorialActionState, continuation);
                return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Flow flow, Continuation continuation) {
            super(2, continuation);
            this.$this_mapToTutorialState = flow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_mapToTutorialState, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [T, com.android.systemui.inputdevice.tutorial.ui.composable.TutorialActionState$NotStarted] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                Ref$ObjectRef ref$ObjectRefM = DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(obj);
                ref$ObjectRefM.element = TutorialActionState.NotStarted.INSTANCE;
                Flow flow = this.$this_mapToTutorialState;
                C05831 c05831 = new C05831();
                c05831.$lastState = ref$ObjectRefM;
                c05831.$$this$flow = flowCollector;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = SpillingKt.nullOutSpilledVariable(ref$ObjectRefM);
                this.label = 1;
                if (flow.collect(c05831, this) == coroutine_suspended) {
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

    public static final Flow mapToTutorialState(Flow flow) {
        return FlowKt.flow(new AnonymousClass1(flow, null));
    }

    public static final TutorialActionState toTutorialActionState(GestureState gestureState, TutorialAnimationProperties tutorialAnimationProperties, TutorialActionState tutorialActionState) {
        if (Intrinsics.areEqual(gestureState, GestureState.NotStarted.INSTANCE)) {
            return TutorialActionState.NotStarted.INSTANCE;
        }
        if (gestureState instanceof GestureState.InProgress) {
            TutorialActionState.InProgress inProgress = new TutorialActionState.InProgress(((GestureState.InProgress) gestureState).getProgress(), tutorialAnimationProperties.getProgressStartMarker(), tutorialAnimationProperties.getProgressEndMarker());
            return ((tutorialActionState instanceof TutorialActionState.InProgressAfterError) || (tutorialActionState instanceof TutorialActionState.Error)) ? new TutorialActionState.InProgressAfterError(inProgress) : inProgress;
        }
        if (gestureState instanceof GestureState.PartialSuccess) {
            return TutorialActionState.PartialSuccess.INSTANCE;
        }
        if (gestureState instanceof GestureState.Finished) {
            return new TutorialActionState.Finished(tutorialAnimationProperties.getSuccessAnimation());
        }
        if (Intrinsics.areEqual(gestureState, GestureState.Error.INSTANCE)) {
            return TutorialActionState.Error.INSTANCE;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
