package com.coui.appcompat.passworddial.olivelink;

import com.coui.appcompat.passworddial.olivelink.PasswordDialKeyOpticsParams;
import com.coui.iola.ColorData;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class PasswordDialKeyOpticsParamsExtKt {
    private static final PasswordDialKeyOpticsParams passwordDialKeyOpticsParamsDefault = new PasswordDialKeyOpticsParams(new ColorData(1.0f, 1.0f, 1.0f, 1.0f), 0.25f, 0.0f, 0.0f, 0.7f, 0.7f, 30.0f);

    public static final PasswordDialKeyOpticsParams get(PasswordDialKeyOpticsParams.Companion companion) {
        return passwordDialKeyOpticsParamsDefault;
    }

    public static final void observe(PasswordDialKeyOpticsParams passwordDialKeyOpticsParams, Object obj, Function1 function1) {
    }

    public static final PasswordDialKeyOpticsParams get(PasswordDialKeyOpticsParams.Companion companion, String str, String str2) {
        return passwordDialKeyOpticsParamsDefault;
    }
}
