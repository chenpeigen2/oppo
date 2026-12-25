package com.oplus.vfxsdk.common;

import com.oplus.vfxsdk.common.parameter.ICallback;
import com.oplus.vfxsdk.common.parameter.IUpdate;
import com.oplus.vfxsdk.rsview.RuntimeShaderAnimator$doInit$cb$1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AbsAnimator$initStateParams$1$1$update$1 implements IUpdate {
    public /* synthetic */ ICallback $cb;
    public /* synthetic */ int $index;

    @Override // com.oplus.vfxsdk.common.parameter.IUpdate
    public void updateValue(String str, Object obj) {
        ICallback iCallback = this.$cb;
        if (iCallback != null) {
            ((RuntimeShaderAnimator$doInit$cb$1) iCallback).callback(Integer.valueOf(this.$index), str, obj);
        }
    }

    @Override // com.oplus.vfxsdk.common.parameter.IUpdate
    public void updateValueIndex(ChannelData channelData, String str, Object obj, int i) {
        IUpdate.DefaultImpls.updateValueIndex(this, channelData, str, obj, i);
    }
}
