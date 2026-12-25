package androidx.compose.animation.core;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MutableTransitionState extends TransitionState {
    private final MutableState currentState$delegate;
    private final MutableState targetState$delegate;

    public MutableTransitionState(Object obj) {
        this.currentState$delegate = SnapshotStateKt.mutableStateOf(obj, SnapshotStateKt.structuralEqualityPolicy());
        this.targetState$delegate = SnapshotStateKt.mutableStateOf(obj, SnapshotStateKt.structuralEqualityPolicy());
    }

    @Override // androidx.compose.animation.core.TransitionState
    public Object getCurrentState() {
        return this.currentState$delegate.getValue();
    }

    @Override // androidx.compose.animation.core.TransitionState
    public Object getTargetState() {
        return this.targetState$delegate.getValue();
    }

    public final boolean isIdle() {
        return Intrinsics.areEqual(getCurrentState(), getTargetState()) && !isRunning$animation_core();
    }

    @Override // androidx.compose.animation.core.TransitionState
    public void setCurrentState$animation_core(Object obj) {
        this.currentState$delegate.setValue(obj);
    }

    @Override // androidx.compose.animation.core.TransitionState
    /* renamed from: setTargetState, reason: merged with bridge method [inline-methods] */
    public void setTargetState$animation_core(Object obj) {
        this.targetState$delegate.setValue(obj);
    }

    @Override // androidx.compose.animation.core.TransitionState
    public void transitionConfigured$animation_core(Transition transition) {
    }
}
