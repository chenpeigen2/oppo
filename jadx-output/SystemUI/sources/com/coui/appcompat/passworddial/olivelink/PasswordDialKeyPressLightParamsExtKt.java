package com.coui.appcompat.passworddial.olivelink;

import com.coui.appcompat.passworddial.olivelink.PasswordDialKeyPressLightParams;
import com.coui.iola.SpringData;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class PasswordDialKeyPressLightParamsExtKt {
    private static final PasswordDialKeyPressLightParams passwordDialKeyPressLightParamsDefault = new PasswordDialKeyPressLightParams(0.00390625f, new SpringData(0.0f, 0.35f, 0.0f), new SpringData(0.0f, 0.25f, 0.0f));

    public static final PasswordDialKeyPressLightParams get(PasswordDialKeyPressLightParams.Companion companion) {
        return passwordDialKeyPressLightParamsDefault;
    }

    public static final void observe(PasswordDialKeyPressLightParams passwordDialKeyPressLightParams, Object obj, Function1 function1) {
    }

    public static final PasswordDialKeyPressLightParams get(PasswordDialKeyPressLightParams.Companion companion, String str, String str2) {
        return passwordDialKeyPressLightParamsDefault;
    }
}
