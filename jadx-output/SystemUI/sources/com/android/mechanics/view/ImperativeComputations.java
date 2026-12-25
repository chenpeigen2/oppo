package com.android.mechanics.view;

import android.animation.ValueAnimator;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.mechanics.debug.DebugInspector;
import com.android.mechanics.debug.FrameData;
import com.android.mechanics.impl.Computations;
import com.android.mechanics.impl.DiscontinuityAnimation;
import com.android.mechanics.impl.GuaranteeState;
import com.android.mechanics.spec.InputDirection;
import com.android.mechanics.spec.MotionSpec;
import com.android.mechanics.spec.SegmentData;
import com.android.mechanics.spring.SpringState;
import com.android.wm.shell.common.split.DividerView$$ExternalSyntheticLambda1;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ImperativeComputations extends Computations implements GestureContextUpdateListener {
    private final ValueAnimator animationFrameDriver;
    public long currentAnimationTimeNanos;
    public float currentInput;
    private DebugInspector debugInspector;
    public float directMappedVelocity;
    private final ViewGestureContext gestureContext;
    public boolean isActive;
    public boolean isAnimatingUninterrupted;
    private final String label;
    private DiscontinuityAnimation lastAnimation;
    private InputDirection lastDirection;
    public long lastFrameTimeNanos;
    public float lastGestureDragOffset;
    public long lastGuaranteeState;
    public long lastHapticsTimeNanos;
    public float lastInput;
    private SegmentData lastSegment;
    public long lastSpringState;
    private final List<ViewMotionValueListener> listeners;
    private final ViewMotionValue motionValue;
    private MotionSpec spec;
    public final float stableThreshold;

    public ImperativeComputations(ViewMotionValue viewMotionValue, float f, ViewGestureContext viewGestureContext, MotionSpec motionSpec, float f2, String str) {
        this.motionValue = viewMotionValue;
        this.gestureContext = viewGestureContext;
        this.stableThreshold = f2;
        this.label = str;
        viewGestureContext.addUpdateCallback(this);
        this.spec = motionSpec;
        this.currentInput = f;
        this.currentAnimationTimeNanos = -1L;
        this.lastSegment = getSpec().segmentAtInput(getCurrentInput(), getCurrentDirection());
        this.lastGuaranteeState = GuaranteeState.Companion.m5207getInactiveuOrO5Yk();
        this.lastAnimation = DiscontinuityAnimation.Companion.getNone();
        this.lastSpringState = getLastAnimation().m5202getSpringStartStatecKNkDq8();
        this.lastFrameTimeNanos = -1L;
        this.lastInput = getCurrentInput();
        this.lastGestureDragOffset = getCurrentGestureDragOffset();
        this.lastHapticsTimeNanos = -1L;
        this.lastDirection = getCurrentDirection();
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setFloatValues(Float.MIN_VALUE, Float.MAX_VALUE);
        valueAnimator.setDuration(Long.MAX_VALUE);
        valueAnimator.setRepeatMode(1);
        valueAnimator.setRepeatCount(-1);
        valueAnimator.start();
        ImperativeComputations$animationFrameDriver$1$1 imperativeComputations$animationFrameDriver$1$1 = new ImperativeComputations$animationFrameDriver$1$1();
        imperativeComputations$animationFrameDriver$1$1.this$0 = this;
        imperativeComputations$animationFrameDriver$1$1.$this_apply = valueAnimator;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(imperativeComputations$animationFrameDriver$1$1);
        this.animationFrameDriver = valueAnimator;
        this.isActive = true;
        this.listeners = new ArrayList();
    }

    public final void dispose() {
        if (!this.isActive) {
            Path$$ExternalSyntheticBUOutline0.m((Object) Bundler$$ExternalSyntheticOutline0.m("ViewMotionValue[", getLabel(), "] is already disposed"));
            return;
        }
        if (this.animationFrameDriver.isRunning()) {
            this.animationFrameDriver.pause();
        }
        this.animationFrameDriver.end();
        setActive(false);
        this.listeners.clear();
    }

    public final void ensureFrameRequested() {
        if (this.animationFrameDriver.isPaused()) {
            this.animationFrameDriver.resume();
        }
    }

    public final ValueAnimator getAnimationFrameDriver() {
        return this.animationFrameDriver;
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.CurrentFrameInput
    public long getCurrentAnimationTimeNanos() {
        return this.currentAnimationTimeNanos;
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
        return this.currentInput;
    }

    public final DebugInspector getDebugInspector() {
        return this.debugInspector;
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.LastFrameState
    public float getDirectMappedVelocity() {
        return this.directMappedVelocity;
    }

    public final ViewGestureContext getGestureContext() {
        return this.gestureContext;
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.StaticConfig, com.android.mechanics.ManagedMotionValue, com.android.mechanics.MotionValueState
    public String getLabel() {
        return this.label;
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.LastFrameState
    public DiscontinuityAnimation getLastAnimation() {
        return this.lastAnimation;
    }

    public final InputDirection getLastDirection() {
        return this.lastDirection;
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.LastFrameState
    public long getLastFrameTimeNanos() {
        return this.lastFrameTimeNanos;
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.LastFrameState
    public float getLastGestureDragOffset() {
        return this.lastGestureDragOffset;
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.LastFrameState
    /* renamed from: getLastGuaranteeState-uOrO5Yk */
    public long mo5144getLastGuaranteeStateuOrO5Yk() {
        return this.lastGuaranteeState;
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.LastFrameState
    public long getLastHapticsTimeNanos() {
        return this.lastHapticsTimeNanos;
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.LastFrameState
    public float getLastInput() {
        return this.lastInput;
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.LastFrameState
    public SegmentData getLastSegment() {
        return this.lastSegment;
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.LastFrameState
    /* renamed from: getLastSpringState-cKNkDq8 */
    public long mo5145getLastSpringStatecKNkDq8() {
        return this.lastSpringState;
    }

    public final List<ViewMotionValueListener> getListeners() {
        return this.listeners;
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.CurrentFrameInput
    public MotionSpec getSpec() {
        return this.spec;
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.StaticConfig
    public float getStableThreshold() {
        return this.stableThreshold;
    }

    public final void setActive(boolean z) {
        this.isActive = z;
        DebugInspector debugInspector = this.debugInspector;
        if (debugInspector != null) {
            debugInspector.setActive$frameworks__libs__systemui__mechanics__android_common__mechanics(z);
        }
    }

    public final void setAnimatingUninterrupted(boolean z) {
        this.isAnimatingUninterrupted = z;
    }

    public void setCurrentAnimationTimeNanos(long j) {
        this.currentAnimationTimeNanos = j;
    }

    public void setCurrentInput(float f) {
        if (this.currentInput == f) {
            return;
        }
        this.currentInput = f;
        ensureFrameRequested();
    }

    public final void setDebugInspector(DebugInspector debugInspector) {
        this.debugInspector = debugInspector;
    }

    public void setDirectMappedVelocity(float f) {
        this.directMappedVelocity = f;
    }

    public void setLastAnimation(DiscontinuityAnimation discontinuityAnimation) {
        this.lastAnimation = discontinuityAnimation;
    }

    public final void setLastDirection(InputDirection inputDirection) {
        this.lastDirection = inputDirection;
    }

    public void setLastFrameTimeNanos(long j) {
        this.lastFrameTimeNanos = j;
    }

    public void setLastGestureDragOffset(float f) {
        this.lastGestureDragOffset = f;
    }

    /* renamed from: setLastGuaranteeState-6TW4NV0, reason: not valid java name */
    public void m5290setLastGuaranteeState6TW4NV0(long j) {
        this.lastGuaranteeState = j;
    }

    @Override // com.android.mechanics.impl.Computations, com.android.mechanics.impl.LastFrameState
    public void setLastHapticsTimeNanos(long j) {
        this.lastHapticsTimeNanos = j;
    }

    public void setLastInput(float f) {
        this.lastInput = f;
    }

    public void setLastSegment(SegmentData segmentData) {
        this.lastSegment = segmentData;
    }

    /* renamed from: setLastSpringState-uI_N40U, reason: not valid java name */
    public void m5291setLastSpringStateuI_N40U(long j) {
        this.lastSpringState = j;
    }

    public void setSpec(MotionSpec motionSpec) {
        if (Intrinsics.areEqual(this.spec, motionSpec)) {
            return;
        }
        this.spec = motionSpec;
        ensureFrameRequested();
    }

    public final boolean updateOutputValue(long j) {
        boolean z = false;
        if (!this.isActive) {
            Path$$ExternalSyntheticBUOutline0.m((Object) Bundler$$ExternalSyntheticOutline0.m("ViewMotionValue(", getLabel(), ") is already disposed."));
            return false;
        }
        setCurrentAnimationTimeNanos(j * 1000000);
        Computations.ComputedValues currentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics = getCurrentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics();
        DebugInspector debugInspector = this.debugInspector;
        if (debugInspector != null) {
            debugInspector.setFrame$frameworks__libs__systemui__mechanics__android_common__mechanics(new FrameData(getCurrentInput(), getCurrentDirection(), getCurrentGestureDragOffset(), getCurrentAnimationTimeNanos(), m5197getCurrentSpringStatecKNkDq8(), currentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics.getSegment(), currentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics.getAnimation(), getComputedIsOutputFixed()));
        }
        if (Intrinsics.areEqual(currentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics.getSegment().getSpec(), MotionSpec.Companion.getInitiallyUndefined())) {
            return true;
        }
        List<ViewMotionValueListener> list = this.listeners;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((DividerView$$ExternalSyntheticLambda1) list.get(i)).onMotionValueUpdated(this.motionValue);
        }
        if (this.isAnimatingUninterrupted) {
            setDirectMappedVelocity(computeDirectMappedVelocity(getCurrentAnimationTimeNanos() - getLastFrameTimeNanos()));
        } else {
            setDirectMappedVelocity(0.0f);
        }
        boolean computedIsStable = getComputedIsStable();
        if (!Intrinsics.areEqual(getLastSegment(), currentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics.getSegment())) {
            setLastSegment(currentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics.getSegment());
            computedIsStable = false;
        }
        if (!GuaranteeState.m5203equalsimpl0(mo5144getLastGuaranteeStateuOrO5Yk(), currentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics.m5199getGuaranteeuOrO5Yk())) {
            m5290setLastGuaranteeState6TW4NV0(currentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics.m5199getGuaranteeuOrO5Yk());
            computedIsStable = false;
        }
        if (!Intrinsics.areEqual(getLastAnimation(), currentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics.getAnimation())) {
            setLastAnimation(currentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics.getAnimation());
            computedIsStable = false;
        }
        if (!SpringState.m5284equalsimpl0(mo5145getLastSpringStatecKNkDq8(), m5197getCurrentSpringStatecKNkDq8())) {
            m5291setLastSpringStateuI_N40U(m5197getCurrentSpringStatecKNkDq8());
            computedIsStable = false;
        }
        if (getLastInput() != getCurrentInput()) {
            setLastInput(getCurrentInput());
            computedIsStable = false;
        }
        if (getLastGestureDragOffset() != getCurrentGestureDragOffset()) {
            setLastGestureDragOffset(getCurrentGestureDragOffset());
            computedIsStable = false;
        }
        if (this.lastDirection != getCurrentDirection()) {
            this.lastDirection = getCurrentDirection();
        } else {
            z = computedIsStable;
        }
        setLastFrameTimeNanos(getCurrentAnimationTimeNanos());
        this.isAnimatingUninterrupted = !z;
        return z;
    }
}
