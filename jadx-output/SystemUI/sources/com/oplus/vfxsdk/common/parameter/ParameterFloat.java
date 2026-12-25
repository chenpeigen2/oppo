package com.oplus.vfxsdk.common.parameter;

import android.animation.ObjectAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ParameterFloat extends AbsParameter {
    public ParameterFloat(Param param, IUpdate iUpdate) {
        super(param, iUpdate);
    }

    @Override // com.oplus.vfxsdk.common.parameter.IParameter
    public Float copyValue() {
        return (Float) getValue();
    }

    public ObjectAnimator createAnimator(float f) {
        return ObjectAnimator.ofFloat(this, new ParameterFloatProperty(Float.TYPE), ((Number) getValue()).floatValue(), f);
    }

    @Override // com.oplus.vfxsdk.common.parameter.AbsParameter, com.oplus.vfxsdk.common.parameter.IParameter
    public final /* bridge */ /* synthetic */ ObjectAnimator createAnimator(Object obj) {
        return createAnimator(((Number) obj).floatValue());
    }
}
