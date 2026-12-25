package com.android.systemui.qs.panels.data.repository;

import android.util.Log;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TileSquishinessRepository {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "TileSquishinessRepository";
    private final MutableStateFlow _squishiness;
    private final StateFlow squishiness;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public TileSquishinessRepository() {
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Float.valueOf(1.0f));
        this._squishiness = MutableStateFlow;
        this.squishiness = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow getSquishiness() {
        return this.squishiness;
    }

    public final void setSquishinessValue(float f) {
        float fFloatValue;
        MutableStateFlow mutableStateFlow = this._squishiness;
        Float fValueOf = Float.valueOf(f);
        if (Float.isNaN(fValueOf.floatValue())) {
            fValueOf = null;
        }
        if (fValueOf != null) {
            fFloatValue = fValueOf.floatValue();
        } else {
            Float fValueOf2 = Float.valueOf(1.0f);
            Log.w(TAG, "Received NaN value for squishiness, defaulting to " + fValueOf2.floatValue());
            fFloatValue = fValueOf2.floatValue();
        }
        mutableStateFlow.setValue(Float.valueOf(fFloatValue));
    }
}
