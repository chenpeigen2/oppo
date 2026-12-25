package com.android.systemui.shared.utils;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceUtils {
    public static final DeviceUtils INSTANCE = new DeviceUtils();
    private static final Lazy isTablet$delegate = LazyKt__LazyJVMKt.lazy(new DeviceUtils$$ExternalSyntheticLambda0());

    public static boolean isTablet() {
        return ((Boolean) isTablet$delegate.getValue()).booleanValue();
    }
}
