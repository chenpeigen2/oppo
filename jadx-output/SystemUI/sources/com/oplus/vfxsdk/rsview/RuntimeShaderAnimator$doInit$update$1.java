package com.oplus.vfxsdk.rsview;

import com.oplus.vfxsdk.common.ChannelData;
import com.oplus.vfxsdk.common.parameter.IUpdate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class RuntimeShaderAnimator$doInit$update$1 implements IUpdate {
    public /* synthetic */ RuntimeShaderAnimator this$0;

    @Override // com.oplus.vfxsdk.common.parameter.IUpdate
    public void updateValue(String str, Object obj) {
        this.this$0.updateAnimValue(str, obj, 0);
    }

    @Override // com.oplus.vfxsdk.common.parameter.IUpdate
    public void updateValueIndex(ChannelData channelData, String str, Object obj, int i) {
        this.this$0.updateAnimValue(str, obj, i);
    }
}
