package com.android.mechanics.view;

import com.android.mechanics.debug.DebugInspector;
import com.android.mechanics.debug.FrameData;
import com.android.mechanics.spec.MotionSpec;
import com.android.mechanics.spec.SegmentKey;
import com.android.mechanics.spec.SemanticKey;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DisposableHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ViewMotionValue implements DisposableHandle {
    public static final Companion Companion = new Companion();
    public static final String TAG = "ViewMotionValue";
    private AtomicInteger debugInspectorRefCount;
    private final ImperativeComputations impl;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.mechanics.view.ViewMotionValue$debugInspector$1, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass1 implements DisposableHandle, FunctionAdapter {
        public /* synthetic */ ViewMotionValue $tmp0;

        @Override // kotlinx.coroutines.DisposableHandle
        public final void dispose() {
            ViewMotionValue.access$onDisposeDebugInspector(this.$tmp0);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof DisposableHandle) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(0, this.$tmp0, ViewMotionValue.class, "onDisposeDebugInspector", "onDisposeDebugInspector()V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    public /* synthetic */ ViewMotionValue(float f, ViewGestureContext viewGestureContext, MotionSpec motionSpec, String str, int i) {
        this(f, viewGestureContext, (i & 4) != 0 ? MotionSpec.Companion.getIdentity() : motionSpec, (i & 8) != 0 ? null : str, 0.01f);
    }

    public static final void access$onDisposeDebugInspector(ViewMotionValue viewMotionValue) {
        if (viewMotionValue.debugInspectorRefCount.decrementAndGet() == 0) {
            viewMotionValue.impl.setDebugInspector(null);
        }
    }

    public final void addUpdateCallback(ViewMotionValueListener viewMotionValueListener) {
        ImperativeComputations imperativeComputations = this.impl;
        if (imperativeComputations.isActive) {
            imperativeComputations.getListeners().add(viewMotionValueListener);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
        }
    }

    public final DebugInspector debugInspector() {
        if (this.debugInspectorRefCount.getAndIncrement() == 0) {
            ImperativeComputations imperativeComputations = this.impl;
            FrameData frameData = new FrameData(imperativeComputations.getLastInput(), this.impl.getLastSegment().getDirection(), this.impl.getLastGestureDragOffset(), this.impl.getLastFrameTimeNanos(), this.impl.mo5145getLastSpringStatecKNkDq8(), this.impl.getLastSegment(), this.impl.getLastAnimation(), this.impl.getComputedIsOutputFixed());
            ImperativeComputations imperativeComputations2 = this.impl;
            boolean z = imperativeComputations2.isActive;
            boolean zIsRunning = imperativeComputations2.getAnimationFrameDriver().isRunning();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$tmp0 = this;
            VarHandle.storeStoreFence();
            imperativeComputations.setDebugInspector(new DebugInspector(frameData, z, zIsRunning, anonymousClass1));
        }
        DebugInspector debugInspector = this.impl.getDebugInspector();
        if (debugInspector != null) {
            return debugInspector;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
        return null;
    }

    @Override // kotlinx.coroutines.DisposableHandle
    public final void dispose() {
        this.impl.dispose();
    }

    public final <T> T get(SemanticKey semanticKey) {
        return (T) this.impl.computedSemanticState(semanticKey);
    }

    public final float getInput() {
        return this.impl.getCurrentInput();
    }

    public final String getLabel() {
        return this.impl.getLabel();
    }

    public final float getOutput() {
        return this.impl.getComputedOutput();
    }

    public final float getOutputTarget() {
        return this.impl.getComputedOutputTarget();
    }

    public final SegmentKey getSegmentKey() {
        return this.impl.getCurrentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics().getSegment().getKey();
    }

    public final MotionSpec getSpec() {
        return this.impl.getSpec();
    }

    public final void removeUpdateCallback(ViewMotionValueListener viewMotionValueListener) {
        this.impl.getListeners().remove(viewMotionValueListener);
    }

    public final void setInput(float f) {
        this.impl.setCurrentInput(f);
    }

    public final void setSpec(MotionSpec motionSpec) {
        this.impl.setSpec(motionSpec);
    }

    public ViewMotionValue(float f, ViewGestureContext viewGestureContext, MotionSpec motionSpec) {
        this(f, viewGestureContext, motionSpec, (String) null, 24);
    }

    public ViewMotionValue(float f, ViewGestureContext viewGestureContext, MotionSpec motionSpec, String str) {
        this(f, viewGestureContext, motionSpec, str, 16);
    }

    public ViewMotionValue(float f, ViewGestureContext viewGestureContext, MotionSpec motionSpec, String str, float f2) {
        this.impl = new ImperativeComputations(this, f, viewGestureContext, motionSpec, f2, str);
        this.debugInspectorRefCount = new AtomicInteger(0);
    }

    public ViewMotionValue(float f, ViewGestureContext viewGestureContext) {
        this(f, viewGestureContext, (MotionSpec) null, (String) null, 28);
    }
}
