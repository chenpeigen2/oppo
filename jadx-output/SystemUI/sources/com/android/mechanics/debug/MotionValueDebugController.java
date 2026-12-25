package com.android.mechanics.debug;

import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.android.mechanics.MotionValueState;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MotionValueDebugController {
    private final SnapshotStateList observedMotionValues = SnapshotStateKt.mutableStateListOf();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.mechanics.debug.MotionValueDebugController$register$1, reason: invalid class name */
    public final class AnonymousClass1 implements DisposableHandle {
        public /* synthetic */ MotionValueState $motionValue;
        public /* synthetic */ MotionValueDebugController this$0;

        @Override // kotlinx.coroutines.DisposableHandle
        public final void dispose() {
            this.this$0.observedMotionValues.remove(this.$motionValue);
        }
    }

    public final List<MotionValueState> getObserved() {
        return this.observedMotionValues;
    }

    public final DisposableHandle register(MotionValueState motionValueState) {
        this.observedMotionValues.add(motionValueState);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$motionValue = motionValueState;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
