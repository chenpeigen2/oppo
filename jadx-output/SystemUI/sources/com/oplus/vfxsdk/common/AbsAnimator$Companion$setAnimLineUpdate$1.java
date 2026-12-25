package com.oplus.vfxsdk.common;

import com.oplus.vfxsdk.common.parameter.IParameter;
import com.oplus.vfxsdk.common.parameter.IUpdate;
import com.oplus.vfxsdk.common.parameter.ParameterFloat;
import com.oplus.vfxsdk.common.parameter.ParameterInt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AbsAnimator$Companion$setAnimLineUpdate$1 implements IUpdate {
    public /* synthetic */ IParameter $parameter;

    @Override // com.oplus.vfxsdk.common.parameter.IUpdate
    public void updateValue(String str, Object obj) {
        IParameter iParameter = this.$parameter;
        if (iParameter instanceof ParameterFloat) {
            ((ParameterFloat) iParameter).updateValue((Float) obj);
        } else if (iParameter instanceof ParameterInt) {
            ((ParameterInt) iParameter).updateValue((Integer) obj);
        }
    }

    @Override // com.oplus.vfxsdk.common.parameter.IUpdate
    public void updateValueIndex(ChannelData channelData, String str, Object obj, int i) {
        IUpdate.DefaultImpls.updateValueIndex(this, channelData, str, obj, i);
    }
}
