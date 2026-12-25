package com.oplus.vfxsdk.common.parameter;

import com.oplus.vfxsdk.common.ChannelData;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IUpdate {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public abstract class DefaultImpls {
        public static void updateValueIndex(IUpdate iUpdate, ChannelData channelData, String str, Object obj, int i) {
            iUpdate.updateValue(str, obj);
        }
    }

    void updateValue(String str, Object obj);

    void updateValueIndex(ChannelData channelData, String str, Object obj, int i);
}
