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
import com.android.mechanics.debug.FrameData;
import com.android.mechanics.impl.Computations;
import com.android.mechanics.impl.DiscontinuityAnimation;
import com.android.mechanics.spec.InputDirection;
import com.android.mechanics.spec.MotionSpec;
import com.android.mechanics.spec.SegmentData;
import com.android.mechanics.spec.SegmentKey;
import com.android.mechanics.spec.SemanticKey;
import com.android.mechanics.spring.SpringState;
import java.lang.invoke.VarHandle;
import kotlin.Function;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DisposableHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ManagedMotionComputation extends Computations implements ManagedMotionValue {
    private DebugInspector debugInspector;
    public int debugInspectorRefCount;
    public float directMappedVelocity;
    private final String label;
    private final MotionValueCollection owner;
    private MotionSpec spec;
    private final Function0 specProvider;
    private final MutableFloatState output$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(Float.NaN);
    private final MutableFloatState outputTarget$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(Float.NaN);
    private final MutableState isStable$delegate = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
    private Computations.ComputedValues capturedComputedValues = getCurrentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics();
    public long capturedSpringState = m5197getCurrentSpringStatecKNkDq8();
    private Computations.ComputedValues lastComputedValues = this.capturedComputedValues;
    public long lastSpringState = SpringState.Companion.m5288getAtRestcKNkDq8();
    private final MutableLongState lastHapticsTimeNanos$delegate = SnapshotLongStateKt.mutableLongStateOf(-1);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.mechanics.ManagedMotionComputation$debugInspector$1, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass1 implements DisposableHandle, FunctionAdapter {
        public /* synthetic */ ManagedMotionComputation $tmp0;

        @Override // kotlinx.coroutines.DisposableHandle
        public final void dispose() {
            ManagedMotionComputation.access$onDisposeDebugInspector(this.$tmp0);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof DisposableHandle) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(0, this.$tmp0, ManagedMotionComputation.class, "onDisposeDebugInspector", "onDisposeDebugInspector()V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    public ManagedMotionComputation(MotionValueCollection motionValueCollection, Function0 function0, String str) {
        this.owner = motionValueCollection;
        this.specProvider = function0;
        this.label = str;
        this.spec = (MotionSpec) function0.invoke();
    }

    public static final void access$onDisposeDebugInspector(ManagedMotionComputation managedMotionComputation) {
        int i = managedMotionComputation.debugInspectorRefCount - 1;
        managedMotionComputation.debugInspectorRefCount = i;
        if (i == 0) {
            managedMotionComputation.debugInspector = null;
        }
    }

    @Override // com.android.mechanics.ManagedMotionValue, com.android.mechanics.MotionValueState
    public DebugInspector debugInspector() {
        int i = this.debugInspectorRefCount + 1;
        this.debugInspectorRefCount = i;
        if (i == 1) {
            FrameData frameData = new FrameData(getLastInput(), getLastSegment().getDirection(), getLastGestureDragOffset(), getLastFrameTimeNanos(), mo5145getLastSpringStatecKNkDq8(), getLastSegment(), getLastAnimation(), getComputedIsOutputFixed());
            MotionValueCollection motionValueCollection = this.owner;
            boolean z = motionValueCollection.isActive;
            boolean z2 = motionValueCollection.isAnimating;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$tmp0 = this;
            VarHandle.storeStoreFence();
            this.debugInspector = new DebugInspector(frameData, z, z2, anonymousClass1);
        }
        DebugInspector debugInspector = this.debugInspector;
        if (debugInspector != null) {
            return debugInspector;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
        return null;
    }

    @Override // kotlinx.coroutines.DisposableHandle
    public final void dispose() {
        this.owner.onDispose$frameworks__libs__systemui__mechanics__android_common__mechanics(this);
    }

    @Override // com.android.mechanics.ManagedMotionValue, com.android.mechanics.MotionValueState
    public <T> T get(SemanticKey semanticKey) {
        SegmentData segment = this.capturedComputedValues.getSegment();
        return (T) segment.getSpec().semanticState(semanticKey, segment.getKey());
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.CurrentFrameInput
    public long getCurrentAnimationTimeNanos() {
        return this.owner.getCurrentAnimationTimeNanos$frameworks__libs__systemui__mechanics__android_common__mechanics();
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.CurrentFrameInput
    public InputDirection getCurrentDirection() {
        return this.owner.getCurrentDirection();
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.CurrentFrameInput
    public float getCurrentGestureDragOffset() {
        return this.owner.getCurrentGestureDragOffset();
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.CurrentFrameInput
    public float getCurrentInput() {
        return this.owner.getCurrentInput();
    }

    public final DebugInspector getDebugInspector() {
        return this.debugInspector;
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.LastFrameState
    public float getDirectMappedVelocity() {
        return this.directMappedVelocity;
    }

    @Override // com.android.mechanics.ManagedMotionValue, com.android.mechanics.MotionValueState, androidx.compose.runtime.FloatState
    public float getFloatValue() {
        return getOutput();
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.StaticConfig, com.android.mechanics.ManagedMotionValue, com.android.mechanics.MotionValueState
    public String getLabel() {
        return this.label;
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.LastFrameState
    public DiscontinuityAnimation getLastAnimation() {
        return this.lastComputedValues.getAnimation();
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.LastFrameState
    public long getLastFrameTimeNanos() {
        return this.owner.getLastFrameTimeNanos$frameworks__libs__systemui__mechanics__android_common__mechanics();
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.LastFrameState
    public float getLastGestureDragOffset() {
        return this.owner.getLastGestureDragOffset$frameworks__libs__systemui__mechanics__android_common__mechanics();
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.LastFrameState
    /* renamed from: getLastGuaranteeState-uOrO5Yk, reason: not valid java name */
    public long mo5144getLastGuaranteeStateuOrO5Yk() {
        return this.lastComputedValues.m5199getGuaranteeuOrO5Yk();
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.LastFrameState
    public long getLastHapticsTimeNanos() {
        return ((SnapshotMutableLongStateImpl) this.lastHapticsTimeNanos$delegate).getLongValue();
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.LastFrameState
    public float getLastInput() {
        return this.owner.getLastInput$frameworks__libs__systemui__mechanics__android_common__mechanics();
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.LastFrameState
    public SegmentData getLastSegment() {
        return this.lastComputedValues.getSegment();
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.LastFrameState
    /* renamed from: getLastSpringState-cKNkDq8, reason: not valid java name */
    public long mo5145getLastSpringStatecKNkDq8() {
        return this.lastSpringState;
    }

    @Override // com.android.mechanics.ManagedMotionValue, com.android.mechanics.MotionValueState
    public float getOutput() {
        return this.output$delegate.getFloatValue();
    }

    @Override // com.android.mechanics.ManagedMotionValue, com.android.mechanics.MotionValueState
    public float getOutputTarget() {
        return this.outputTarget$delegate.getFloatValue();
    }

    @Override // com.android.mechanics.ManagedMotionValue, com.android.mechanics.MotionValueState
    public SegmentKey getSegmentKey() {
        return this.capturedComputedValues.getSegment().getKey();
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.CurrentFrameInput
    public MotionSpec getSpec() {
        return this.spec;
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.StaticConfig
    public float getStableThreshold() {
        return this.owner.getStableThreshold$frameworks__libs__systemui__mechanics__android_common__mechanics();
    }

    @Override // com.android.mechanics.ManagedMotionValue, com.android.mechanics.MotionValueState, androidx.compose.runtime.FloatState, androidx.compose.runtime.State
    public /* bridge */ /* synthetic */ Float getValue() {
        return super.getValue();
    }

    public final boolean isStable() {
        return ((Boolean) this.isStable$delegate.getValue()).booleanValue();
    }

    public final void onActivate() {
        this.capturedComputedValues = getCurrentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics();
        long jM5197getCurrentSpringStatecKNkDq8 = m5197getCurrentSpringStatecKNkDq8();
        this.capturedSpringState = jM5197getCurrentSpringStatecKNkDq8;
        this.lastComputedValues = this.capturedComputedValues;
        m5146setLastSpringStateuI_N40U(jM5197getCurrentSpringStatecKNkDq8);
        onFrameStart(false);
        DebugInspector debugInspector = this.debugInspector;
        if (debugInspector != null) {
            debugInspector.setAnimating$frameworks__libs__systemui__mechanics__android_common__mechanics(true);
        }
        DebugInspector debugInspector2 = this.debugInspector;
        if (debugInspector2 != null) {
            debugInspector2.setActive$frameworks__libs__systemui__mechanics__android_common__mechanics(true);
        }
    }

    public final void onDeactivate() {
        DebugInspector debugInspector = this.debugInspector;
        if (debugInspector != null) {
            debugInspector.setAnimating$frameworks__libs__systemui__mechanics__android_common__mechanics(false);
        }
        DebugInspector debugInspector2 = this.debugInspector;
        if (debugInspector2 != null) {
            debugInspector2.setActive$frameworks__libs__systemui__mechanics__android_common__mechanics(false);
        }
    }

    public final boolean onFrameStart(boolean z) {
        this.spec = (MotionSpec) this.specProvider.invoke();
        if (isSameSegmentAndAtRest()) {
            setOutputTarget(getLastSegment().getMapping().map(getCurrentInput()));
            setOutput(getOutputTarget());
            setStable(true);
        } else {
            this.lastComputedValues = this.capturedComputedValues;
            m5146setLastSpringStateuI_N40U(this.capturedSpringState);
            this.capturedComputedValues = getCurrentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics();
            this.capturedSpringState = m5197getCurrentSpringStatecKNkDq8();
            setOutputTarget(this.capturedComputedValues.getSegment().getMapping().map(getCurrentInput()));
            setOutput(SpringState.m5285getDisplacementimpl(this.capturedSpringState) + getOutputTarget());
            setStable(SpringState.m5284equalsimpl0(this.capturedSpringState, SpringState.Companion.m5288getAtRestcKNkDq8()));
        }
        setDirectMappedVelocity(z ? computeDirectMappedVelocity(getCurrentAnimationTimeNanos() - getLastFrameTimeNanos()) : 0.0f);
        DebugInspector debugInspector = this.debugInspector;
        if (debugInspector != null) {
            debugInspector.setFrame$frameworks__libs__systemui__mechanics__android_common__mechanics(new FrameData(getCurrentInput(), getCurrentDirection(), getCurrentGestureDragOffset(), getCurrentAnimationTimeNanos(), this.capturedSpringState, this.capturedComputedValues.getSegment(), this.capturedComputedValues.getAnimation(), getComputedIsOutputFixed()));
        }
        if (isSameSegmentAndAtRest()) {
            return false;
        }
        return (SpringState.m5284equalsimpl0(mo5145getLastSpringStatecKNkDq8(), this.capturedSpringState) && Intrinsics.areEqual(this.lastComputedValues, this.capturedComputedValues)) ? false : true;
    }

    public final void setDebugInspector(DebugInspector debugInspector) {
        this.debugInspector = debugInspector;
    }

    public void setDirectMappedVelocity(float f) {
        this.directMappedVelocity = f;
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.LastFrameState
    public void setLastHapticsTimeNanos(long j) {
        ((SnapshotMutableLongStateImpl) this.lastHapticsTimeNanos$delegate).setLongValue(j);
    }

    /* renamed from: setLastSpringState-uI_N40U, reason: not valid java name */
    public void m5146setLastSpringStateuI_N40U(long j) {
        this.lastSpringState = j;
    }

    public void setOutput(float f) {
        ((SnapshotMutableFloatStateImpl) this.output$delegate).setFloatValue(f);
    }

    public void setOutputTarget(float f) {
        ((SnapshotMutableFloatStateImpl) this.outputTarget$delegate).setFloatValue(f);
    }

    public void setStable(boolean z) {
        this.isStable$delegate.setValue(Boolean.valueOf(z));
    }

    public final boolean wantWakeup() {
        return !Intrinsics.areEqual(this.specProvider.invoke(), this.capturedComputedValues.getSegment().getSpec());
    }

    @Override // com.android.mechanics.ManagedMotionValue, com.android.mechanics.MotionValueState, androidx.compose.runtime.FloatState, androidx.compose.runtime.State
    public /* bridge */ /* synthetic */ Object getValue() {
        return super.getValue();
    }
}
