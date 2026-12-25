package com.android.settingslib.media;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class MediaDeviceUtilKt {
    public static final boolean isPhoneMediaDevice(int i) {
        if (i == 2 || i == 3 || i == 4 || i == 5 || i == 6 || i == 19 || i == 22 || i == 29) {
            return true;
        }
        switch (i) {
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                return true;
            default:
                return false;
        }
    }
}
