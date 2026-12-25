package com.android.mechanics.debug;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import com.android.mechanics.MotionValueState;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DebugMotionValueNode extends Modifier.Node implements CompositionLocalConsumerModifierNode, ObserverModifierNode {
    private MotionValueDebugController debugger;
    private MotionValueState motionValue;
    private DisposableHandle registration;

    /* renamed from: $r8$lambda$Xa3nUw5VYe5jvSMQjqWMM-C9Ipg, reason: not valid java name */
    public static Unit m5178$r8$lambda$Xa3nUw5VYe5jvSMQjqWMMC9Ipg(DebugMotionValueNode debugMotionValueNode) {
        debugMotionValueNode.debugger = (MotionValueDebugController) CompositionLocalConsumerModifierNodeKt.currentValueOf(debugMotionValueNode, MotionValueDebuggerKt.getLocalMotionValueDebugController());
        return Unit.INSTANCE;
    }

    public DebugMotionValueNode(MotionValueState motionValueState) {
        this.motionValue = motionValueState;
    }

    public final MotionValueState getMotionValue() {
        return this.motionValue;
    }

    public final DisposableHandle getRegistration$frameworks__libs__systemui__mechanics__android_common__mechanics() {
        return this.registration;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        onObservedReadsChanged();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        this.debugger = null;
        DisposableHandle disposableHandle = this.registration;
        if (disposableHandle != null) {
            disposableHandle.dispose();
        }
        this.registration = null;
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void onObservedReadsChanged() {
        DisposableHandle disposableHandle = this.registration;
        if (disposableHandle != null) {
            disposableHandle.dispose();
        }
        DebugMotionValueNode$$ExternalSyntheticLambda0 debugMotionValueNode$$ExternalSyntheticLambda0 = new DebugMotionValueNode$$ExternalSyntheticLambda0();
        debugMotionValueNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ObserverModifierNodeKt.observeReads(this, debugMotionValueNode$$ExternalSyntheticLambda0);
        MotionValueDebugController motionValueDebugController = this.debugger;
        this.registration = motionValueDebugController != null ? motionValueDebugController.register(this.motionValue) : null;
    }

    public final void setMotionValue(MotionValueState motionValueState) {
        MotionValueDebugController motionValueDebugController = this.debugger;
        this.registration = motionValueDebugController != null ? motionValueDebugController.register(motionValueState) : null;
        this.motionValue = motionValueState;
    }

    public final void setRegistration$frameworks__libs__systemui__mechanics__android_common__mechanics(DisposableHandle disposableHandle) {
        this.registration = disposableHandle;
    }
}
