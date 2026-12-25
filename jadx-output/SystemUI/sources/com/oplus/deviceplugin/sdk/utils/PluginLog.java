package com.oplus.deviceplugin.sdk.utils;

import android.util.Log;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PluginLog {
    public static final PluginLog INSTANCE = new PluginLog();
    private static final String TAG_PREFIX = "[DevicePlugin].";

    public final void d(String str, String str2) {
        Log.d(CarZone$$ExternalSyntheticOutline0.m(TAG_PREFIX, str, ".(", Thread.currentThread().getName(), ")"), str2);
    }

    public final void e(String str, String str2) {
        Log.e(CarZone$$ExternalSyntheticOutline0.m(TAG_PREFIX, str, ".(", Thread.currentThread().getName(), ")"), str2);
    }

    public final void i(String str, String str2) {
        Log.i(CarZone$$ExternalSyntheticOutline0.m(TAG_PREFIX, str, ".(", Thread.currentThread().getName(), ")"), str2);
    }

    public final void w(String str, String str2) {
        Log.w(CarZone$$ExternalSyntheticOutline0.m(TAG_PREFIX, str, ".(", Thread.currentThread().getName(), ")"), str2);
    }
}
