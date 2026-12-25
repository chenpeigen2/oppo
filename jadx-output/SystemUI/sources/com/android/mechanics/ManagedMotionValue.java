package com.android.mechanics;

import com.android.mechanics.debug.DebugInspector;
import com.android.mechanics.spec.SegmentKey;
import com.android.mechanics.spec.SemanticKey;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface ManagedMotionValue extends MotionValueState, DisposableHandle {
    @Override // com.android.mechanics.MotionValueState
    /* synthetic */ DebugInspector debugInspector();

    @Override // com.android.mechanics.MotionValueState
    /* synthetic */ Object get(SemanticKey semanticKey);

    @Override // com.android.mechanics.MotionValueState, androidx.compose.runtime.FloatState
    /* synthetic */ float getFloatValue();

    @Override // com.android.mechanics.MotionValueState
    /* synthetic */ String getLabel();

    @Override // com.android.mechanics.MotionValueState
    /* synthetic */ float getOutput();

    @Override // com.android.mechanics.MotionValueState
    /* synthetic */ float getOutputTarget();

    @Override // com.android.mechanics.MotionValueState
    /* synthetic */ SegmentKey getSegmentKey();

    @Override // com.android.mechanics.MotionValueState, androidx.compose.runtime.FloatState, androidx.compose.runtime.State
    /* bridge */ /* synthetic */ default Float getValue() {
        return super.getValue();
    }

    @Override // com.android.mechanics.MotionValueState, androidx.compose.runtime.FloatState, androidx.compose.runtime.State
    /* bridge */ /* synthetic */ default Object getValue() {
        return super.getValue();
    }
}
