package com.oplus.vfxsdk.common.parameter;

import android.animation.ObjectAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ParameterFloatArray extends AbsParameter {
    public ParameterFloatArray(Param param, IUpdate iUpdate) {
        super(param, iUpdate);
    }

    @Override // com.oplus.vfxsdk.common.parameter.IParameter
    public float[] copyValue() {
        return (float[]) ((float[]) getValue()).clone();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.vfxsdk.common.parameter.AbsParameter, com.oplus.vfxsdk.common.parameter.IParameter
    public ObjectAnimator createAnimator(float[] fArr) {
        return ObjectAnimator.ofObject(this, new ParameterFloatArrayProperty(float[].class), new FloatArrayEvaluator(), getValue(), fArr);
    }
}
