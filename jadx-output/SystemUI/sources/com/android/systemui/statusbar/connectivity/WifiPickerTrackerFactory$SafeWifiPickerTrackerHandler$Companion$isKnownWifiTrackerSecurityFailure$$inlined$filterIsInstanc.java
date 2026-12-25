package com.android.systemui.statusbar.connectivity;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WifiPickerTrackerFactory$SafeWifiPickerTrackerHandler$Companion$isKnownWifiTrackerSecurityFailure$$inlined$filterIsInstance$1 implements Function1 {
    public static final WifiPickerTrackerFactory$SafeWifiPickerTrackerHandler$Companion$isKnownWifiTrackerSecurityFailure$$inlined$filterIsInstance$1 INSTANCE = new WifiPickerTrackerFactory$SafeWifiPickerTrackerHandler$Companion$isKnownWifiTrackerSecurityFailure$$inlined$filterIsInstance$1();

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf(obj instanceof SecurityException);
    }
}
