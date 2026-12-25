package com.coui.appcompat.passworddial.olivelink;

import com.coui.appcompat.passworddial.olivelink.PasswordDialKeyBlurParams;
import com.coui.iola.ColorData;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class PasswordDialKeyBlurParamsExtKt {
    private static final PasswordDialKeyBlurParams passwordDialKeyBlurParamsDefault = new PasswordDialKeyBlurParams(66.67f, 2.0f, new ColorData(0.6f, 0.6f, 0.6f, 0.4f), new ColorData(0.36078432f, 0.36078432f, 0.36078432f, 0.5f));

    public static final PasswordDialKeyBlurParams get(PasswordDialKeyBlurParams.Companion companion) {
        return passwordDialKeyBlurParamsDefault;
    }

    public static final void observe(PasswordDialKeyBlurParams passwordDialKeyBlurParams, Object obj, Function1 function1) {
    }

    public static final PasswordDialKeyBlurParams get(PasswordDialKeyBlurParams.Companion companion, String str, String str2) {
        return passwordDialKeyBlurParamsDefault;
    }
}
