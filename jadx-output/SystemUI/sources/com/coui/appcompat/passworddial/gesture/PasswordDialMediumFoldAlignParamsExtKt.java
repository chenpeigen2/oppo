package com.coui.appcompat.passworddial.gesture;

import com.coui.appcompat.passworddial.gesture.PasswordDialMediumFoldAlignParams;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class PasswordDialMediumFoldAlignParamsExtKt {
    private static final PasswordDialMediumFoldAlignParams passwordDialMediumFoldAlignParamsDefault = new PasswordDialMediumFoldAlignParams(0.12f, 0.0f, 0.12f, 0.28f, 48.0f, 400.0f, 0.5f);

    public static final PasswordDialMediumFoldAlignParams get(PasswordDialMediumFoldAlignParams.Companion companion) {
        return passwordDialMediumFoldAlignParamsDefault;
    }

    public static final void observe(PasswordDialMediumFoldAlignParams passwordDialMediumFoldAlignParams, Object obj, Function1 function1) {
    }

    public static final PasswordDialMediumFoldAlignParams get(PasswordDialMediumFoldAlignParams.Companion companion, String str, String str2) {
        return passwordDialMediumFoldAlignParamsDefault;
    }
}
