package com.coui.appcompat.passworddial.olivelink;

import com.coui.appcompat.passworddial.olivelink.PasswordDialKeyInnerShadowParams;
import com.coui.iola.ColorData;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class PasswordDialKeyInnerShadowParamsExtKt {
    private static final PasswordDialKeyInnerShadowParams passwordDialKeyInnerShadowParamsDefault = new PasswordDialKeyInnerShadowParams(new ColorData(1.0f, 1.0f, 1.0f, 1.0f), 0.0f, 0.004f, 0.3f, 26.67f, 0.0f, 22.67f, 1.55f, 1.74f, 20.0f, 16.0f, 1.0f, 20.0f, 0.68f);

    public static final PasswordDialKeyInnerShadowParams get(PasswordDialKeyInnerShadowParams.Companion companion) {
        return passwordDialKeyInnerShadowParamsDefault;
    }

    public static final void observe(PasswordDialKeyInnerShadowParams passwordDialKeyInnerShadowParams, Object obj, Function1 function1) {
    }

    public static final PasswordDialKeyInnerShadowParams get(PasswordDialKeyInnerShadowParams.Companion companion, String str, String str2) {
        return passwordDialKeyInnerShadowParamsDefault;
    }
}
