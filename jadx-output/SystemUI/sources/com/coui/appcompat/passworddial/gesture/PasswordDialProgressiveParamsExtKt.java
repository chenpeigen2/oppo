package com.coui.appcompat.passworddial.gesture;

import com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveParams;
import com.coui.iola.SpringData;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class PasswordDialProgressiveParamsExtKt {
    private static final PasswordDialProgressiveParams passwordDialProgressiveParamsDefault = new PasswordDialProgressiveParams(false, false, 120.0f, 50.0f, 0.35f, 0.0f, 20.0f, new SpringData(0.25f, 0.6f, 0.0f), 0.0f, 1.0f, 15.0f, 0.06f, 0.55f);

    public static final PasswordDialProgressiveParams get(PasswordDialProgressiveParams.Companion companion) {
        return passwordDialProgressiveParamsDefault;
    }

    public static final void observe(PasswordDialProgressiveParams passwordDialProgressiveParams, Object obj, Function1 function1) {
    }

    public static final PasswordDialProgressiveParams get(PasswordDialProgressiveParams.Companion companion, String str, String str2) {
        return passwordDialProgressiveParamsDefault;
    }
}
