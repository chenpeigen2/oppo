package com.android.mechanics;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotLongStateKt;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import androidx.compose.runtime.SnapshotMutableLongStateImpl;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.mechanics.debug.DebugInspector;
import com.android.mechanics.haptics.HapticPlayer;
import com.android.mechanics.impl.Computations;
import com.android.mechanics.impl.DiscontinuityAnimation;
import com.android.mechanics.impl.GuaranteeState;
import com.android.mechanics.spec.InputDirection;
import com.android.mechanics.spec.MotionSpec;
import com.android.mechanics.spec.SegmentData;
import com.android.mechanics.spring.SpringState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ObservableComputations extends Computations {
    private DebugInspector debugInspector;
    public boolean debugIsAnimating;
    public float directMappedVelocity;
    private final GestureContext gestureContext;
    private final HapticPlayer hapticPlayer;
    private final Function0 inputProvider;
    public boolean isActive;
    private final String label;
    private final Function0 specProvider;
    public final float stableThreshold;
    private final MutableLongState currentAnimationTimeNanos$delegate = SnapshotLongStateKt.mutableLongStateOf(-1);
    private final MutableLongState lastHapticsTimeNanos$delegate = SnapshotLongStateKt.mutableLongStateOf(-1);
    private final MutableState lastSegment$delegate = SnapshotStateKt.mutableStateOf(getSpec().segmentAtInput(getCurrentInput(), getCurrentDirection()), SnapshotStateKt.referentialEqualityPolicy());
    private final MutableLongState _lastGuaranteeStatePacked$delegate = SnapshotLongStateKt.mutableLongStateOf(GuaranteeState.Companion.m5207getInactiveuOrO5Yk());
    private final MutableState lastAnimation$delegate = SnapshotStateKt.mutableStateOf(DiscontinuityAnimation.Companion.getNone(), SnapshotStateKt.referentialEqualityPolicy());
    private final MutableLongState _lastSpringStatePacked$delegate = SnapshotLongStateKt.mutableLongStateOf(getLastAnimation().m5202getSpringStartStatecKNkDq8());
    private final MutableLongState lastFrameTimeNanos$delegate = SnapshotLongStateKt.mutableLongStateOf(-1);
    private final MutableFloatState lastInput$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(getCurrentInput());
    private final MutableFloatState lastGestureDragOffset$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(getCurrentGestureDragOffset());
    private final MutableState snappedToInput$delegate = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.mechanics.ObservableComputations$keepRunning$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ObservableComputations.this.keepRunning(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.mechanics.ObservableComputations$keepRunning$6, reason: invalid class name */
    final class AnonymousClass6 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass6 anonymousClass6 = new AnonymousClass6(2, continuation);
            anonymousClass6.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass6;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass6) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: $r8$lambda$f8Akfu2-iNquXA1gq2AjnDu0tEM, reason: not valid java name */
    public static Unit m5147$r8$lambda$f8Akfu2iNquXA1gq2AjnDu0tEM(ObservableComputations observableComputations, Ref$ObjectRef ref$ObjectRef, Ref$LongRef ref$LongRef, Ref$ObjectRef ref$ObjectRef2, Ref$LongRef ref$LongRef2, Ref$LongRef ref$LongRef3, Ref$FloatRef ref$FloatRef, Ref$FloatRef ref$FloatRef2, long j) {
        observableComputations.setCurrentAnimationTimeNanos(j);
        if (observableComputations.getSnappedToInput()) {
            return Unit.INSTANCE;
        }
        observableComputations.setLastSegment((SegmentData) ref$ObjectRef.element);
        observableComputations.m5148setLastGuaranteeState6TW4NV0(ref$LongRef.element);
        observableComputations.setLastAnimation((DiscontinuityAnimation) ref$ObjectRef2.element);
        observableComputations.m5149setLastSpringStateuI_N40U(ref$LongRef2.element);
        observableComputations.setLastFrameTimeNanos(ref$LongRef3.element);
        observableComputations.setLastInput(ref$FloatRef.element);
        observableComputations.setLastGestureDragOffset(ref$FloatRef2.element);
        return Unit.INSTANCE;
    }

    public ObservableComputations(Function0 function0, GestureContext gestureContext, Function0 function02, float f, String str, HapticPlayer hapticPlayer) {
        this.inputProvider = function0;
        this.gestureContext = gestureContext;
        this.specProvider = function02;
        this.stableThreshold = f;
        this.label = str;
        this.hapticPlayer = hapticPlayer;
    }

    private final boolean getSnappedToInput() {
        return ((Boolean) this.snappedToInput$delegate.getValue()).booleanValue();
    }

    private final long get_lastGuaranteeStatePacked() {
        return ((SnapshotMutableLongStateImpl) this._lastGuaranteeStatePacked$delegate).getLongValue();
    }

    private final long get_lastSpringStatePacked() {
        return ((SnapshotMutableLongStateImpl) this._lastSpringStatePacked$delegate).getLongValue();
    }

    private final void setSnappedToInput(boolean z) {
        this.snappedToInput$delegate.setValue(Boolean.valueOf(z));
    }

    private final void set_lastGuaranteeStatePacked(long j) {
        ((SnapshotMutableLongStateImpl) this._lastGuaranteeStatePacked$delegate).setLongValue(j);
    }

    private final void set_lastSpringStatePacked(long j) {
        ((SnapshotMutableLongStateImpl) this._lastSpringStatePacked$delegate).setLongValue(j);
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.CurrentFrameInput
    public long getCurrentAnimationTimeNanos() {
        return ((SnapshotMutableLongStateImpl) this.currentAnimationTimeNanos$delegate).getLongValue();
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.CurrentFrameInput
    public InputDirection getCurrentDirection() {
        return this.gestureContext.getDirection();
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.CurrentFrameInput
    public float getCurrentGestureDragOffset() {
        return this.gestureContext.getDragOffset();
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.CurrentFrameInput
    public float getCurrentInput() {
        return ((Number) this.inputProvider.invoke()).floatValue();
    }

    public final DebugInspector getDebugInspector() {
        return this.debugInspector;
    }

    public final boolean getDebugIsAnimating() {
        return this.debugIsAnimating;
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.LastFrameState
    public float getDirectMappedVelocity() {
        return this.directMappedVelocity;
    }

    public final GestureContext getGestureContext() {
        return this.gestureContext;
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.StaticConfig, com.android.mechanics.ManagedMotionValue, com.android.mechanics.MotionValueState
    public String getLabel() {
        return this.label;
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.LastFrameState
    public DiscontinuityAnimation getLastAnimation() {
        return (DiscontinuityAnimation) this.lastAnimation$delegate.getValue();
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.LastFrameState
    public long getLastFrameTimeNanos() {
        return ((SnapshotMutableLongStateImpl) this.lastFrameTimeNanos$delegate).getLongValue();
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.LastFrameState
    public float getLastGestureDragOffset() {
        return this.lastGestureDragOffset$delegate.getFloatValue();
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.LastFrameState
    /* renamed from: getLastGuaranteeState-uOrO5Yk */
    public long mo5144getLastGuaranteeStateuOrO5Yk() {
        long j = get_lastGuaranteeStatePacked();
        GuaranteeState.Companion companion = GuaranteeState.Companion;
        return j;
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.LastFrameState
    public long getLastHapticsTimeNanos() {
        return ((SnapshotMutableLongStateImpl) this.lastHapticsTimeNanos$delegate).getLongValue();
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.LastFrameState
    public float getLastInput() {
        return this.lastInput$delegate.getFloatValue();
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.LastFrameState
    public SegmentData getLastSegment() {
        return (SegmentData) this.lastSegment$delegate.getValue();
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.LastFrameState
    /* renamed from: getLastSpringState-cKNkDq8 */
    public long mo5145getLastSpringStatecKNkDq8() {
        long j = get_lastSpringStatePacked();
        SpringState.Companion companion = SpringState.Companion;
        return j;
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.CurrentFrameInput
    public MotionSpec getSpec() {
        return (MotionSpec) this.specProvider.invoke();
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.StaticConfig
    public float getStableThreshold() {
        return this.stableThreshold;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:37:0x01a6, B:41:0x01b5], limit reached: 96 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0143 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:13:0x005c, B:86:0x0363, B:26:0x0137, B:28:0x0143, B:33:0x018a, B:35:0x01a0, B:37:0x01a6, B:55:0x021d, B:59:0x0230, B:63:0x0243, B:65:0x024b, B:68:0x0257, B:76:0x02b1, B:78:0x02bf, B:82:0x0308, B:71:0x026e, B:72:0x0281, B:75:0x029f, B:62:0x023b, B:58:0x0228, B:41:0x01b5, B:43:0x01c5, B:45:0x01d8, B:47:0x01e8, B:48:0x01f0, B:50:0x01fc, B:51:0x0204, B:53:0x0210, B:34:0x019c, B:20:0x00a9, B:25:0x0127), top: B:94:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x018a A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:13:0x005c, B:86:0x0363, B:26:0x0137, B:28:0x0143, B:33:0x018a, B:35:0x01a0, B:37:0x01a6, B:55:0x021d, B:59:0x0230, B:63:0x0243, B:65:0x024b, B:68:0x0257, B:76:0x02b1, B:78:0x02bf, B:82:0x0308, B:71:0x026e, B:72:0x0281, B:75:0x029f, B:62:0x023b, B:58:0x0228, B:41:0x01b5, B:43:0x01c5, B:45:0x01d8, B:47:0x01e8, B:48:0x01f0, B:50:0x01fc, B:51:0x0204, B:53:0x0210, B:34:0x019c, B:20:0x00a9, B:25:0x0127), top: B:94:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x019c A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:13:0x005c, B:86:0x0363, B:26:0x0137, B:28:0x0143, B:33:0x018a, B:35:0x01a0, B:37:0x01a6, B:55:0x021d, B:59:0x0230, B:63:0x0243, B:65:0x024b, B:68:0x0257, B:76:0x02b1, B:78:0x02bf, B:82:0x0308, B:71:0x026e, B:72:0x0281, B:75:0x029f, B:62:0x023b, B:58:0x0228, B:41:0x01b5, B:43:0x01c5, B:45:0x01d8, B:47:0x01e8, B:48:0x01f0, B:50:0x01fc, B:51:0x0204, B:53:0x0210, B:34:0x019c, B:20:0x00a9, B:25:0x0127), top: B:94:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01c5 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:13:0x005c, B:86:0x0363, B:26:0x0137, B:28:0x0143, B:33:0x018a, B:35:0x01a0, B:37:0x01a6, B:55:0x021d, B:59:0x0230, B:63:0x0243, B:65:0x024b, B:68:0x0257, B:76:0x02b1, B:78:0x02bf, B:82:0x0308, B:71:0x026e, B:72:0x0281, B:75:0x029f, B:62:0x023b, B:58:0x0228, B:41:0x01b5, B:43:0x01c5, B:45:0x01d8, B:47:0x01e8, B:48:0x01f0, B:50:0x01fc, B:51:0x0204, B:53:0x0210, B:34:0x019c, B:20:0x00a9, B:25:0x0127), top: B:94:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01e8 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:13:0x005c, B:86:0x0363, B:26:0x0137, B:28:0x0143, B:33:0x018a, B:35:0x01a0, B:37:0x01a6, B:55:0x021d, B:59:0x0230, B:63:0x0243, B:65:0x024b, B:68:0x0257, B:76:0x02b1, B:78:0x02bf, B:82:0x0308, B:71:0x026e, B:72:0x0281, B:75:0x029f, B:62:0x023b, B:58:0x0228, B:41:0x01b5, B:43:0x01c5, B:45:0x01d8, B:47:0x01e8, B:48:0x01f0, B:50:0x01fc, B:51:0x0204, B:53:0x0210, B:34:0x019c, B:20:0x00a9, B:25:0x0127), top: B:94:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01fc A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:13:0x005c, B:86:0x0363, B:26:0x0137, B:28:0x0143, B:33:0x018a, B:35:0x01a0, B:37:0x01a6, B:55:0x021d, B:59:0x0230, B:63:0x0243, B:65:0x024b, B:68:0x0257, B:76:0x02b1, B:78:0x02bf, B:82:0x0308, B:71:0x026e, B:72:0x0281, B:75:0x029f, B:62:0x023b, B:58:0x0228, B:41:0x01b5, B:43:0x01c5, B:45:0x01d8, B:47:0x01e8, B:48:0x01f0, B:50:0x01fc, B:51:0x0204, B:53:0x0210, B:34:0x019c, B:20:0x00a9, B:25:0x0127), top: B:94:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0210 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:13:0x005c, B:86:0x0363, B:26:0x0137, B:28:0x0143, B:33:0x018a, B:35:0x01a0, B:37:0x01a6, B:55:0x021d, B:59:0x0230, B:63:0x0243, B:65:0x024b, B:68:0x0257, B:76:0x02b1, B:78:0x02bf, B:82:0x0308, B:71:0x026e, B:72:0x0281, B:75:0x029f, B:62:0x023b, B:58:0x0228, B:41:0x01b5, B:43:0x01c5, B:45:0x01d8, B:47:0x01e8, B:48:0x01f0, B:50:0x01fc, B:51:0x0204, B:53:0x0210, B:34:0x019c, B:20:0x00a9, B:25:0x0127), top: B:94:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0228 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:13:0x005c, B:86:0x0363, B:26:0x0137, B:28:0x0143, B:33:0x018a, B:35:0x01a0, B:37:0x01a6, B:55:0x021d, B:59:0x0230, B:63:0x0243, B:65:0x024b, B:68:0x0257, B:76:0x02b1, B:78:0x02bf, B:82:0x0308, B:71:0x026e, B:72:0x0281, B:75:0x029f, B:62:0x023b, B:58:0x0228, B:41:0x01b5, B:43:0x01c5, B:45:0x01d8, B:47:0x01e8, B:48:0x01f0, B:50:0x01fc, B:51:0x0204, B:53:0x0210, B:34:0x019c, B:20:0x00a9, B:25:0x0127), top: B:94:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x023b A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:13:0x005c, B:86:0x0363, B:26:0x0137, B:28:0x0143, B:33:0x018a, B:35:0x01a0, B:37:0x01a6, B:55:0x021d, B:59:0x0230, B:63:0x0243, B:65:0x024b, B:68:0x0257, B:76:0x02b1, B:78:0x02bf, B:82:0x0308, B:71:0x026e, B:72:0x0281, B:75:0x029f, B:62:0x023b, B:58:0x0228, B:41:0x01b5, B:43:0x01c5, B:45:0x01d8, B:47:0x01e8, B:48:0x01f0, B:50:0x01fc, B:51:0x0204, B:53:0x0210, B:34:0x019c, B:20:0x00a9, B:25:0x0127), top: B:94:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x024b A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:13:0x005c, B:86:0x0363, B:26:0x0137, B:28:0x0143, B:33:0x018a, B:35:0x01a0, B:37:0x01a6, B:55:0x021d, B:59:0x0230, B:63:0x0243, B:65:0x024b, B:68:0x0257, B:76:0x02b1, B:78:0x02bf, B:82:0x0308, B:71:0x026e, B:72:0x0281, B:75:0x029f, B:62:0x023b, B:58:0x0228, B:41:0x01b5, B:43:0x01c5, B:45:0x01d8, B:47:0x01e8, B:48:0x01f0, B:50:0x01fc, B:51:0x0204, B:53:0x0210, B:34:0x019c, B:20:0x00a9, B:25:0x0127), top: B:94:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0257 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:13:0x005c, B:86:0x0363, B:26:0x0137, B:28:0x0143, B:33:0x018a, B:35:0x01a0, B:37:0x01a6, B:55:0x021d, B:59:0x0230, B:63:0x0243, B:65:0x024b, B:68:0x0257, B:76:0x02b1, B:78:0x02bf, B:82:0x0308, B:71:0x026e, B:72:0x0281, B:75:0x029f, B:62:0x023b, B:58:0x0228, B:41:0x01b5, B:43:0x01c5, B:45:0x01d8, B:47:0x01e8, B:48:0x01f0, B:50:0x01fc, B:51:0x0204, B:53:0x0210, B:34:0x019c, B:20:0x00a9, B:25:0x0127), top: B:94:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0281 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:13:0x005c, B:86:0x0363, B:26:0x0137, B:28:0x0143, B:33:0x018a, B:35:0x01a0, B:37:0x01a6, B:55:0x021d, B:59:0x0230, B:63:0x0243, B:65:0x024b, B:68:0x0257, B:76:0x02b1, B:78:0x02bf, B:82:0x0308, B:71:0x026e, B:72:0x0281, B:75:0x029f, B:62:0x023b, B:58:0x0228, B:41:0x01b5, B:43:0x01c5, B:45:0x01d8, B:47:0x01e8, B:48:0x01f0, B:50:0x01fc, B:51:0x0204, B:53:0x0210, B:34:0x019c, B:20:0x00a9, B:25:0x0127), top: B:94:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02bf A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:13:0x005c, B:86:0x0363, B:26:0x0137, B:28:0x0143, B:33:0x018a, B:35:0x01a0, B:37:0x01a6, B:55:0x021d, B:59:0x0230, B:63:0x0243, B:65:0x024b, B:68:0x0257, B:76:0x02b1, B:78:0x02bf, B:82:0x0308, B:71:0x026e, B:72:0x0281, B:75:0x029f, B:62:0x023b, B:58:0x0228, B:41:0x01b5, B:43:0x01c5, B:45:0x01d8, B:47:0x01e8, B:48:0x01f0, B:50:0x01fc, B:51:0x0204, B:53:0x0210, B:34:0x019c, B:20:0x00a9, B:25:0x0127), top: B:94:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0308 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:13:0x005c, B:86:0x0363, B:26:0x0137, B:28:0x0143, B:33:0x018a, B:35:0x01a0, B:37:0x01a6, B:55:0x021d, B:59:0x0230, B:63:0x0243, B:65:0x024b, B:68:0x0257, B:76:0x02b1, B:78:0x02bf, B:82:0x0308, B:71:0x026e, B:72:0x0281, B:75:0x029f, B:62:0x023b, B:58:0x0228, B:41:0x01b5, B:43:0x01c5, B:45:0x01d8, B:47:0x01e8, B:48:0x01f0, B:50:0x01fc, B:51:0x0204, B:53:0x0210, B:34:0x019c, B:20:0x00a9, B:25:0x0127), top: B:94:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x036c  */
    /* JADX WARN: Type inference failed for: r13v0, types: [T, com.android.mechanics.spec.InputDirection] */
    /* JADX WARN: Type inference failed for: r14v5, types: [T, com.android.mechanics.spec.SegmentData] */
    /* JADX WARN: Type inference failed for: r2v15, types: [T, com.android.mechanics.impl.DiscontinuityAnimation] */
    /* JADX WARN: Type inference failed for: r3v30, types: [T, com.android.mechanics.spec.InputDirection] */
    /* JADX WARN: Type inference failed for: r5v0, types: [T, com.android.mechanics.spec.SegmentData] */
    /* JADX WARN: Type inference failed for: r7v0, types: [T, com.android.mechanics.impl.DiscontinuityAnimation] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x02fa -> B:26:0x0137). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x035b -> B:86:0x0363). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object keepRunning(kotlin.jvm.functions.Function0 r32, kotlin.coroutines.Continuation r33) {
        /*
            Method dump skipped, instructions count: 911
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.mechanics.ObservableComputations.keepRunning(kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void setActive(boolean z) {
        this.isActive = z;
        DebugInspector debugInspector = this.debugInspector;
        if (debugInspector != null) {
            debugInspector.setActive$frameworks__libs__systemui__mechanics__android_common__mechanics(z);
        }
    }

    public void setCurrentAnimationTimeNanos(long j) {
        ((SnapshotMutableLongStateImpl) this.currentAnimationTimeNanos$delegate).setLongValue(j);
    }

    public final void setDebugInspector(DebugInspector debugInspector) {
        this.debugInspector = debugInspector;
    }

    public final void setDebugIsAnimating(boolean z) {
        this.debugIsAnimating = z;
        DebugInspector debugInspector = this.debugInspector;
        if (debugInspector != null) {
            debugInspector.setAnimating$frameworks__libs__systemui__mechanics__android_common__mechanics(z);
        }
    }

    public void setDirectMappedVelocity(float f) {
        this.directMappedVelocity = f;
    }

    public void setLastAnimation(DiscontinuityAnimation discontinuityAnimation) {
        this.lastAnimation$delegate.setValue(discontinuityAnimation);
    }

    public void setLastFrameTimeNanos(long j) {
        ((SnapshotMutableLongStateImpl) this.lastFrameTimeNanos$delegate).setLongValue(j);
    }

    public void setLastGestureDragOffset(float f) {
        ((SnapshotMutableFloatStateImpl) this.lastGestureDragOffset$delegate).setFloatValue(f);
    }

    /* renamed from: setLastGuaranteeState-6TW4NV0, reason: not valid java name */
    public void m5148setLastGuaranteeState6TW4NV0(long j) {
        set_lastGuaranteeStatePacked(j);
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.LastFrameState
    public void setLastHapticsTimeNanos(long j) {
        ((SnapshotMutableLongStateImpl) this.lastHapticsTimeNanos$delegate).setLongValue(j);
    }

    public void setLastInput(float f) {
        ((SnapshotMutableFloatStateImpl) this.lastInput$delegate).setFloatValue(f);
    }

    public void setLastSegment(SegmentData segmentData) {
        this.lastSegment$delegate.setValue(segmentData);
    }

    /* renamed from: setLastSpringState-uI_N40U, reason: not valid java name */
    public void m5149setLastSpringStateuI_N40U(long j) {
        set_lastSpringStatePacked(j);
    }

    @Override // com.android.mechanics.impl.Computations
    public final void snapToInput() {
        super.snapToInput();
        Computations.ComputedValues currentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics = getCurrentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics();
        setLastSegment(currentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics.getSegment());
        m5148setLastGuaranteeState6TW4NV0(currentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics.m5199getGuaranteeuOrO5Yk());
        setLastAnimation(currentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics.getAnimation());
        setDirectMappedVelocity(0.0f);
        m5149setLastSpringStateuI_N40U(m5197getCurrentSpringStatecKNkDq8());
        setLastFrameTimeNanos(-1L);
        setLastInput(getCurrentInput());
        setLastGestureDragOffset(getCurrentGestureDragOffset());
        setSnappedToInput(true);
    }
}
