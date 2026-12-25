package com.coui.appcompat.passworddial.olivelink;

import com.coui.appcompat.passworddial.olivelink.PasswordDialEffectSwitchParams;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class PasswordDialEffectSwitchParamsExtKt {
    private static final PasswordDialEffectSwitchParams passwordDialEffectSwitchParamsDefault = new PasswordDialEffectSwitchParams(true, true, true);

    public static final PasswordDialEffectSwitchParams get(PasswordDialEffectSwitchParams.Companion companion) {
        return passwordDialEffectSwitchParamsDefault;
    }

    public static final void observe(PasswordDialEffectSwitchParams passwordDialEffectSwitchParams, Object obj, Function1 function1) {
    }

    public static final PasswordDialEffectSwitchParams get(PasswordDialEffectSwitchParams.Companion companion, String str, String str2) {
        return passwordDialEffectSwitchParamsDefault;
    }
}
