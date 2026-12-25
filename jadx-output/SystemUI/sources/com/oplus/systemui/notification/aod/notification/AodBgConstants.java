package com.oplus.systemui.notification.aod.notification;

import com.oplusos.systemui.common.blurability.BlurMixConfig;
import com.oplusos.systemui.common.blurability.MixColor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodBgConstants {
    public static final AodBgConstants INSTANCE = new AodBgConstants();
    private static final BgAodData EMPTY = new BgAodData(0, MixColor.Companion.getEMPTY(), BlurMixConfig.None.INSTANCE);

    public final BgAodData getEMPTY() {
        return EMPTY;
    }
}
