package com.android.mechanics.debug;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DebugInspector implements DisposableHandle {
    public final /* synthetic */ DisposableHandle $$delegate_0;
    private final MutableState frame$delegate;
    private final MutableState isActive$delegate;
    private final MutableState isAnimating$delegate;

    public DebugInspector(FrameData frameData, boolean z, boolean z2, DisposableHandle disposableHandle) {
        this.$$delegate_0 = disposableHandle;
        this.frame$delegate = SnapshotStateKt.mutableStateOf(frameData, SnapshotStateKt.structuralEqualityPolicy());
        this.isActive$delegate = SnapshotStateKt.mutableStateOf(Boolean.valueOf(z), SnapshotStateKt.structuralEqualityPolicy());
        this.isAnimating$delegate = SnapshotStateKt.mutableStateOf(Boolean.valueOf(z2), SnapshotStateKt.structuralEqualityPolicy());
    }

    @Override // kotlinx.coroutines.DisposableHandle
    public final void dispose() {
        this.$$delegate_0.dispose();
    }

    public final FrameData getFrame() {
        return (FrameData) this.frame$delegate.getValue();
    }

    public final void setActive$frameworks__libs__systemui__mechanics__android_common__mechanics(boolean z) {
        this.isActive$delegate.setValue(Boolean.valueOf(z));
    }

    public final void setAnimating$frameworks__libs__systemui__mechanics__android_common__mechanics(boolean z) {
        this.isAnimating$delegate.setValue(Boolean.valueOf(z));
    }

    public final void setFrame$frameworks__libs__systemui__mechanics__android_common__mechanics(FrameData frameData) {
        this.frame$delegate.setValue(frameData);
    }
}
