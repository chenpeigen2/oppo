package com.oplus.vfxsdk.common;

import com.oplus.vfxsdk.common.parameter.IParameter;
import com.oplus.vfxsdk.common.parameter.IPop;
import com.oplus.vfxsdk.common.parameter.ParameterFloat;
import com.oplus.vfxsdk.common.parameter.ParameterInt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AbsAnimator$Companion$setAnimLinePop$1 implements IPop {
    public /* synthetic */ IParameter $parameter;

    @Override // com.oplus.vfxsdk.common.parameter.IPop
    public Object popValue(ChannelData channelData, String str, int i) {
        IParameter iParameter = this.$parameter;
        return iParameter instanceof ParameterFloat ? ((ParameterFloat) iParameter).getValue() : iParameter instanceof ParameterInt ? ((ParameterInt) iParameter).getValue() : new Object();
    }
}
