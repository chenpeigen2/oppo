package com.coui.appcompat.passworddial.olivelink;

import com.coui.appcompat.passworddial.olivelink.PasswordDialKeyStrokeParams;
import com.coui.iola.ColorData;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class PasswordDialKeyStrokeParamsExtKt {
    private static final PasswordDialKeyStrokeParams passwordDialKeyStrokeParamsDefault = new PasswordDialKeyStrokeParams(new ColorData(1.0f, 1.0f, 1.0f, 1.0f), 1.0f, 8.0f, 1.0f, 6.0f, 0.1f, 0.4f, 0.1f, 0.4f, 0.0f, 4.9f, 0.47f, 0.4f, 0.8f);

    public static final PasswordDialKeyStrokeParams get(PasswordDialKeyStrokeParams.Companion companion) {
        return passwordDialKeyStrokeParamsDefault;
    }

    public static final void observe(PasswordDialKeyStrokeParams passwordDialKeyStrokeParams, Object obj, Function1 function1) {
    }

    public static final PasswordDialKeyStrokeParams get(PasswordDialKeyStrokeParams.Companion companion, String str, String str2) {
        return passwordDialKeyStrokeParamsDefault;
    }
}
