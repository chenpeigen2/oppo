package com.oplus.deviceplugin.sdk.data;

import com.oplus.deviceplugin.sdk.entity.PanelState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract /* synthetic */ class j {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[PanelState.values().length];
        try {
            PanelState panelState = PanelState.INIT;
            iArr[0] = 1;
        } catch (NoSuchFieldError unused) {
        }
        a = iArr;
    }
}
