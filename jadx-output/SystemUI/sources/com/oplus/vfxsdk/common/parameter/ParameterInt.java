package com.oplus.vfxsdk.common.parameter;

import android.animation.ObjectAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ParameterInt extends AbsParameter {
    public ParameterInt(Param param, IUpdate iUpdate) {
        super(param, iUpdate);
    }

    @Override // com.oplus.vfxsdk.common.parameter.IParameter
    public Integer copyValue() {
        return (Integer) getValue();
    }

    public ObjectAnimator createAnimator(int i) {
        return ObjectAnimator.ofInt(this, new ParameterIntProperty(Integer.TYPE), ((Number) getValue()).intValue(), i);
    }

    @Override // com.oplus.vfxsdk.common.parameter.AbsParameter, com.oplus.vfxsdk.common.parameter.IParameter
    public final /* bridge */ /* synthetic */ ObjectAnimator createAnimator(Object obj) {
        return createAnimator(((Number) obj).intValue());
    }
}
