package com.oplus.deviceplugin.sdk.ui.view.progressbar;

import com.oplus.deviceplugin.sdk.entity.BatteryType;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class w {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[BatteryType.values().length];
        try {
            iArr[BatteryType.LEFT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BatteryType.RIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
        int[] iArr2 = new int[com.oplus.deviceplugin.sdk.ui.view.battery.a.values().length];
        try {
            iArr2[2] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            com.oplus.deviceplugin.sdk.ui.view.battery.a aVar = com.oplus.deviceplugin.sdk.ui.view.battery.a.a;
            iArr2[0] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            com.oplus.deviceplugin.sdk.ui.view.battery.a aVar2 = com.oplus.deviceplugin.sdk.ui.view.battery.a.a;
            iArr2[1] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            com.oplus.deviceplugin.sdk.ui.view.battery.a aVar3 = com.oplus.deviceplugin.sdk.ui.view.battery.a.a;
            iArr2[3] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            com.oplus.deviceplugin.sdk.ui.view.battery.a aVar4 = com.oplus.deviceplugin.sdk.ui.view.battery.a.a;
            iArr2[4] = 5;
        } catch (NoSuchFieldError unused7) {
        }
    }
}
