package com.oplus.systemui.utils;

import android.os.SystemProperties;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class WallpaperUtilKt$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Boolean.valueOf(StringsKt__StringsJVMKt.startsWith(SystemProperties.get("ro.boot.hardware", "oplus").toLowerCase(Locale.getDefault()), "mt", false));
    }
}
