package com.oplus.vfxsdk.rsview;

import com.oplus.vfxsdk.common.ChannelData;
import com.oplus.vfxsdk.common.parameter.IPop;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class RuntimeShaderAnimator$doInit$pop$1 implements IPop {
    @Override // com.oplus.vfxsdk.common.parameter.IPop
    public Object popValue(ChannelData channelData, String str, int i) {
        Object channel;
        return (channelData == null || (channel = channelData.getChannel(i)) == null) ? new Object() : channel;
    }
}
