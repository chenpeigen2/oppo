package com.oplus.vfxsdk.common;

import com.oplus.vfxsdk.common.parameter.IUpdate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AnimatorNative$update$1 implements IUpdate {
    @Override // com.oplus.vfxsdk.common.parameter.IUpdate
    public void updateValue(String str, Object obj) {
    }

    @Override // com.oplus.vfxsdk.common.parameter.IUpdate
    public void updateValueIndex(ChannelData channelData, String str, Object obj, int i) {
        if (channelData == null) {
            return;
        }
        channelData.addChannel(obj, i);
    }
}
