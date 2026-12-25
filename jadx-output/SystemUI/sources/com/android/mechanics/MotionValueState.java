package com.android.mechanics;

import androidx.compose.runtime.FloatState;
import com.android.mechanics.debug.DebugInspector;
import com.android.mechanics.spec.SegmentKey;
import com.android.mechanics.spec.SemanticKey;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface MotionValueState extends FloatState {
    DebugInspector debugInspector();

    <T> T get(SemanticKey semanticKey);

    @Override // androidx.compose.runtime.FloatState
    /* synthetic */ float getFloatValue();

    String getLabel();

    float getOutput();

    float getOutputTarget();

    SegmentKey getSegmentKey();

    @Override // androidx.compose.runtime.FloatState, androidx.compose.runtime.State
    /* bridge */ /* synthetic */ default Float getValue() {
        return super.getValue();
    }

    @Override // androidx.compose.runtime.FloatState, androidx.compose.runtime.State
    /* bridge */ /* synthetic */ default Object getValue() {
        return super.getValue();
    }
}
