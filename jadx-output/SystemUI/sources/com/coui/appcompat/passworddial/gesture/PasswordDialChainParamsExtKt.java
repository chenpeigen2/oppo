package com.coui.appcompat.passworddial.gesture;

import com.coui.appcompat.passworddial.gesture.PasswordDialChainParams;
import com.coui.iola.SpringData;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class PasswordDialChainParamsExtKt {
    private static final PasswordDialChainParams passwordDialChainParamsDefault = new PasswordDialChainParams(new SpringData(0.5f, 0.4f, 0.0f), new SpringData(0.5f, 0.4f, 0.0f), 0.07f, 2.2f, 0.07f, 0.12f, 0.12f, 0.15f, 0.15f);

    public static final PasswordDialChainParams get(PasswordDialChainParams.Companion companion) {
        return passwordDialChainParamsDefault;
    }

    public static final void observe(PasswordDialChainParams passwordDialChainParams, Object obj, Function1 function1) {
    }

    public static final PasswordDialChainParams get(PasswordDialChainParams.Companion companion, String str, String str2) {
        return passwordDialChainParamsDefault;
    }
}
