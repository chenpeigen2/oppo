package com.coui.appcompat.passworddial.olivelink;

import com.coui.appcompat.passworddial.olivelink.PasswordDialKeyEnvLightParams;
import com.coui.iola.ColorData;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class PasswordDialKeyEnvLightParamsExtKt {
    private static final PasswordDialKeyEnvLightParams passwordDialKeyEnvLightParamsDefault = new PasswordDialKeyEnvLightParams(new ColorData(1.0f, 1.0f, 1.0f, 1.0f), 0.5f, 1.2f, 94.0f, 1.0f, 0.5f, 0.5f, 15, 0.5f, 2.0f, 4.0f, 1.0f);

    public static final PasswordDialKeyEnvLightParams get(PasswordDialKeyEnvLightParams.Companion companion) {
        return passwordDialKeyEnvLightParamsDefault;
    }

    public static final void observe(PasswordDialKeyEnvLightParams passwordDialKeyEnvLightParams, Object obj, Function1 function1) {
    }

    public static final PasswordDialKeyEnvLightParams get(PasswordDialKeyEnvLightParams.Companion companion, String str, String str2) {
        return passwordDialKeyEnvLightParamsDefault;
    }
}
