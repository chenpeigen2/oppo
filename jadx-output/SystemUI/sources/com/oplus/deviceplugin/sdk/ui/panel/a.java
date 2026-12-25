package com.oplus.deviceplugin.sdk.ui.panel;

import com.oplus.deviceplugin.sdk.entity.PanelState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class a {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[PanelState.values().length];
        try {
            PanelState panelState = PanelState.INIT;
            iArr[2] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            PanelState panelState2 = PanelState.INIT;
            iArr[3] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            PanelState panelState3 = PanelState.INIT;
            iArr[1] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            PanelState panelState4 = PanelState.INIT;
            iArr[4] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}
