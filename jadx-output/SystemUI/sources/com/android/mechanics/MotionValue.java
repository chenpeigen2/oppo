package com.android.mechanics;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.material3.EnterAlwaysScrollBehavior$$ExternalSyntheticLambda0;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.android.mechanics.debug.DebugInspector;
import com.android.mechanics.debug.FrameData;
import com.android.mechanics.haptics.HapticPlayer;
import com.android.mechanics.spec.MotionSpec;
import com.android.mechanics.spec.SegmentKey;
import com.android.mechanics.spec.SemanticKey;
import java.lang.invoke.VarHandle;
import kotlin.Function;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DisposableHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MotionValue implements MotionValueState {
    public static final Companion Companion = new Companion();
    public static final String TAG = "MotionValue";
    public int debugInspectorRefCount;
    private final ObservableComputations impl;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final MotionValue createDerived(MotionValue motionValue, Function0 function0, String str, float f) {
            MotionValue$Companion$$ExternalSyntheticLambda0 motionValue$Companion$$ExternalSyntheticLambda0 = new MotionValue$Companion$$ExternalSyntheticLambda0();
            motionValue$Companion$$ExternalSyntheticLambda0.f$0 = motionValue;
            VarHandle.storeStoreFence();
            return new MotionValue(motionValue$Companion$$ExternalSyntheticLambda0, motionValue.impl.getGestureContext(), new MotionValue$Companion$createDerived$2(SnapshotStateKt.derivedStateOf(function0), State.class, "value", "getValue()Ljava/lang/Object;", 0), str, f, 32);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.mechanics.MotionValue$debugInspector$1, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass1 implements DisposableHandle, FunctionAdapter {
        public /* synthetic */ MotionValue $tmp0;

        @Override // kotlinx.coroutines.DisposableHandle
        public final void dispose() {
            MotionValue.access$onDisposeDebugInspector(this.$tmp0);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof DisposableHandle) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(0, this.$tmp0, MotionValue.class, "onDisposeDebugInspector", "onDisposeDebugInspector()V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.mechanics.MotionValue$keepRunning$1, reason: invalid class name and case insensitive filesystem */
    final class C11591 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C11591(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MotionValue.this.keepRunning(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.mechanics.MotionValue$keepRunning$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MotionValue.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ObservableComputations observableComputations = MotionValue.this.impl;
                EnterAlwaysScrollBehavior$$ExternalSyntheticLambda0 enterAlwaysScrollBehavior$$ExternalSyntheticLambda0 = new EnterAlwaysScrollBehavior$$ExternalSyntheticLambda0();
                this.label = 1;
                if (observableComputations.keepRunning(enterAlwaysScrollBehavior$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
    /* renamed from: com.android.mechanics.MotionValue$keepRunningWhile$2, reason: invalid class name and case insensitive filesystem */
    final class C11602 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $continueRunning;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11602(Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$continueRunning = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MotionValue.this.new C11602(this.$continueRunning, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C11602) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ObservableComputations observableComputations = MotionValue.this.impl;
                Function1 function1 = this.$continueRunning;
                MotionValue motionValue = MotionValue.this;
                MotionValue$keepRunningWhile$2$$ExternalSyntheticLambda0 motionValue$keepRunningWhile$2$$ExternalSyntheticLambda0 = new MotionValue$keepRunningWhile$2$$ExternalSyntheticLambda0();
                motionValue$keepRunningWhile$2$$ExternalSyntheticLambda0.f$0 = function1;
                motionValue$keepRunningWhile$2$$ExternalSyntheticLambda0.f$1 = motionValue;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (observableComputations.keepRunning(motionValue$keepRunningWhile$2$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    public /* synthetic */ MotionValue(Function0 function0, GestureContext gestureContext, PropertyReference0Impl propertyReference0Impl, String str, float f, int i) {
        this(function0, gestureContext, propertyReference0Impl, (i & 8) != 0 ? null : str, (i & 16) != 0 ? 0.01f : f, HapticPlayer.Companion.getNoPlayer());
    }

    public static final void access$onDisposeDebugInspector(MotionValue motionValue) {
        int i = motionValue.debugInspectorRefCount - 1;
        motionValue.debugInspectorRefCount = i;
        if (i == 0) {
            motionValue.impl.setDebugInspector(null);
        }
    }

    @Override // com.android.mechanics.MotionValueState
    public DebugInspector debugInspector() {
        int i = this.debugInspectorRefCount + 1;
        this.debugInspectorRefCount = i;
        if (i == 1) {
            ObservableComputations observableComputations = this.impl;
            FrameData frameData = new FrameData(observableComputations.getLastInput(), this.impl.getLastSegment().getDirection(), this.impl.getLastGestureDragOffset(), this.impl.getLastFrameTimeNanos(), this.impl.mo5145getLastSpringStatecKNkDq8(), this.impl.getLastSegment(), this.impl.getLastAnimation(), this.impl.getComputedIsOutputFixed());
            ObservableComputations observableComputations2 = this.impl;
            boolean z = observableComputations2.isActive;
            boolean debugIsAnimating = observableComputations2.getDebugIsAnimating();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$tmp0 = this;
            VarHandle.storeStoreFence();
            observableComputations.setDebugInspector(new DebugInspector(frameData, z, debugIsAnimating, anonymousClass1));
        }
        DebugInspector debugInspector = this.impl.getDebugInspector();
        if (debugInspector != null) {
            return debugInspector;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
        return null;
    }

    @Override // com.android.mechanics.MotionValueState
    public <T> T get(SemanticKey semanticKey) {
        return (T) this.impl.computedSemanticState(semanticKey);
    }

    @Override // com.android.mechanics.MotionValueState, androidx.compose.runtime.FloatState
    public float getFloatValue() {
        return this.impl.getComputedOutput();
    }

    @Override // com.android.mechanics.MotionValueState
    public String getLabel() {
        return this.impl.getLabel();
    }

    @Override // com.android.mechanics.MotionValueState
    public float getOutput() {
        return this.impl.getComputedOutput();
    }

    @Override // com.android.mechanics.MotionValueState
    public float getOutputTarget() {
        return this.impl.getComputedOutputTarget();
    }

    @Override // com.android.mechanics.MotionValueState
    public SegmentKey getSegmentKey() {
        return this.impl.getCurrentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics().getSegment().getKey();
    }

    public final MotionSpec getSpec() {
        return this.impl.getSpec();
    }

    @Override // com.android.mechanics.MotionValueState, androidx.compose.runtime.FloatState, androidx.compose.runtime.State
    public /* bridge */ /* synthetic */ Float getValue() {
        return super.getValue();
    }

    public final boolean isStable() {
        return this.impl.getComputedIsStable();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object keepRunning(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.android.mechanics.MotionValue.C11591
            if (r0 == 0) goto L13
            r0 = r8
            com.android.mechanics.MotionValue$keepRunning$1 r0 = (com.android.mechanics.MotionValue.C11591) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.mechanics.MotionValue$keepRunning$1 r0 = new com.android.mechanics.MotionValue$keepRunning$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 == r4) goto L2c
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L2c:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L52
        L30:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.CoroutineName r8 = new kotlinx.coroutines.CoroutineName
            java.lang.String r2 = r7.getLabel()
            java.lang.String r5 = "MotionValue("
            java.lang.String r6 = ")"
            java.lang.String r2 = androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0.m(r5, r2, r6)
            r8.<init>(r2)
            com.android.mechanics.MotionValue$keepRunning$2 r2 = new com.android.mechanics.MotionValue$keepRunning$2
            r2.<init>(r3)
            r0.label = r4
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r8, r2, r0)
            if (r7 != r1) goto L52
            return r1
        L52:
            java.lang.AssertionError r7 = new java.lang.AssertionError
            java.lang.String r8 = "Unreachable code"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.mechanics.MotionValue.keepRunning(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object keepRunningWhile(Function1 function1, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(new CoroutineName(Bundler$$ExternalSyntheticOutline0.m("MotionValue(", getLabel(), ")")), new C11602(function1, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.android.mechanics.MotionValueState, androidx.compose.runtime.FloatState, androidx.compose.runtime.State
    public /* bridge */ /* synthetic */ Object getValue() {
        return super.getValue();
    }

    public MotionValue(Function0 function0, GestureContext gestureContext, Function0 function02, String str, float f, HapticPlayer hapticPlayer) {
        this.impl = new ObservableComputations(function0, gestureContext, function02, f, str, hapticPlayer);
    }
}
