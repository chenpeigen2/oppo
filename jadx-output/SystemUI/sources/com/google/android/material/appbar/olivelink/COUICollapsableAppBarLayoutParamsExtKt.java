package com.google.android.material.appbar.olivelink;

import com.coui.iola.SpringData;
import com.google.android.material.appbar.olivelink.COUICollapsableAppBarLayoutParams;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUICollapsableAppBarLayoutParamsExtKt {
    private static final COUICollapsableAppBarLayoutParams cOUICollapsableAppBarLayoutParamsDefault = new COUICollapsableAppBarLayoutParams(0.25f, 0.0f, 0.3f, 0.0f, 0.2f, 0.1f, 0.15f, 0.0f, new SpringData(0.0f, 0.3f, 0.0f), new SpringData(0.0f, 0.15f, 0.0f));

    public static final COUICollapsableAppBarLayoutParams get(COUICollapsableAppBarLayoutParams.Companion companion) {
        return cOUICollapsableAppBarLayoutParamsDefault;
    }

    public static /* synthetic */ COUICollapsableAppBarLayoutParams get$default(COUICollapsableAppBarLayoutParams.Companion companion, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return get(companion, str, str2);
    }

    public static final void observe(COUICollapsableAppBarLayoutParams cOUICollapsableAppBarLayoutParams, Object obj, Function1 function1) {
    }

    public static final COUICollapsableAppBarLayoutParams get(COUICollapsableAppBarLayoutParams.Companion companion, String str, String str2) {
        return cOUICollapsableAppBarLayoutParamsDefault;
    }
}
