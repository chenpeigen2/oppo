package com.coui.appcompat.couiswitch.olivelink;

import com.coui.appcompat.couiswitch.olivelink.COUISwitchParams;
import com.coui.iola.SpringData;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class COUISwitchParamsExtKt {
    private static final COUISwitchParams cOUISwitchParamsDefault = new COUISwitchParams(new SpringData(0.3f, 0.4f, 0.0f), 0.3f, 0.0f, 0.4f, 0.2f, 1000.0f, 4.0f);

    public static final COUISwitchParams get(COUISwitchParams.Companion companion) {
        return cOUISwitchParamsDefault;
    }

    public static final void observe(COUISwitchParams cOUISwitchParams, Object obj, Function1 function1) {
    }

    public static final COUISwitchParams get(COUISwitchParams.Companion companion, String str, String str2) {
        return cOUISwitchParamsDefault;
    }
}
