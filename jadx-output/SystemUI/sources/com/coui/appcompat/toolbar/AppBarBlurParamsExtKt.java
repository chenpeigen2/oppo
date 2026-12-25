package com.coui.appcompat.toolbar;

import com.coui.appcompat.toolbar.AppBarBlurParams;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AppBarBlurParamsExtKt {
    private static final AppBarBlurParams appBarBlurParamsDefault = new AppBarBlurParams(30.0f, 0.0f, 3.0f, 0.0f, 0.4f, 1.0f, 0.0f, 0.7f, 1.0f, 50.0f, 0.8f);

    public static final AppBarBlurParams get(AppBarBlurParams.Companion companion) {
        return appBarBlurParamsDefault;
    }

    public static /* synthetic */ AppBarBlurParams get$default(AppBarBlurParams.Companion companion, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return get(companion, str, str2);
    }

    public static final void observe(AppBarBlurParams appBarBlurParams, Object obj, Function1 function1) {
    }

    public static final AppBarBlurParams get(AppBarBlurParams.Companion companion, String str, String str2) {
        return appBarBlurParamsDefault;
    }
}
