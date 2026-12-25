package com.coui.appcompat.passworddial.olivelink;

import com.coui.appcompat.passworddial.olivelink.PasswordDialDeleteKeyVisibilityParams;
import com.coui.iola.SpringData;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class PasswordDialDeleteKeyVisibilityParamsExtKt {
    private static final PasswordDialDeleteKeyVisibilityParams passwordDialDeleteKeyVisibilityParamsDefault = new PasswordDialDeleteKeyVisibilityParams(0.001f, new SpringData(0.0f, 0.3f, 0.0f), new SpringData(0.0f, 0.25f, 0.0f));

    public static final PasswordDialDeleteKeyVisibilityParams get(PasswordDialDeleteKeyVisibilityParams.Companion companion) {
        return passwordDialDeleteKeyVisibilityParamsDefault;
    }

    public static final void observe(PasswordDialDeleteKeyVisibilityParams passwordDialDeleteKeyVisibilityParams, Object obj, Function1 function1) {
    }

    public static final PasswordDialDeleteKeyVisibilityParams get(PasswordDialDeleteKeyVisibilityParams.Companion companion, String str, String str2) {
        return passwordDialDeleteKeyVisibilityParamsDefault;
    }
}
