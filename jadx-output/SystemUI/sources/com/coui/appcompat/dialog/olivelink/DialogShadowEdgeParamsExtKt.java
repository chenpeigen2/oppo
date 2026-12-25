package com.coui.appcompat.dialog.olivelink;

import com.coui.appcompat.dialog.olivelink.DialogShadowEdgeParams;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class DialogShadowEdgeParamsExtKt {
    private static final DialogShadowEdgeParams dialogShadowEdgeParamsDefault = new DialogShadowEdgeParams(4.0f, 2.0f, 0.6f, 0.3f, 0.0f, 0.0f, 1.0f, 1.0f, 0.4f, 0.0f, 0.03f, 0.0f);

    public static final DialogShadowEdgeParams get(DialogShadowEdgeParams.Companion companion) {
        return dialogShadowEdgeParamsDefault;
    }

    public static final void observe(DialogShadowEdgeParams dialogShadowEdgeParams, Object obj, Function1 function1) {
    }

    public static final DialogShadowEdgeParams get(DialogShadowEdgeParams.Companion companion, String str, String str2) {
        return dialogShadowEdgeParamsDefault;
    }
}
