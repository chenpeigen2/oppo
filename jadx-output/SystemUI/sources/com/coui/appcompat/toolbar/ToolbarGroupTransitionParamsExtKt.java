package com.coui.appcompat.toolbar;

import com.coui.appcompat.toolbar.ToolbarGroupTransitionParams;
import com.coui.iola.SpringData;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ToolbarGroupTransitionParamsExtKt {
    private static final ToolbarGroupTransitionParams toolbarGroupTransitionParamsDefault = new ToolbarGroupTransitionParams(new SpringData(0.0f, 0.2f, 0.0f), new SpringData(0.35f, 0.3f, 0.0f), new SpringData(0.0f, 0.2f, 0.0f), 0.8f, 10.0f, new SpringData(0.0f, 0.2f, 0.0f), new SpringData(0.0f, 0.2f, 0.0f), new SpringData(0.0f, 0.2f, 0.0f), 0.8f, 10.0f, 1.0f, 1.0f, 1.0f, new SpringData(0.0f, 0.2f, 0.0f), new SpringData(0.0f, 0.2f, 0.0f), 0.00390625f);

    public static final ToolbarGroupTransitionParams get(ToolbarGroupTransitionParams.Companion companion) {
        return toolbarGroupTransitionParamsDefault;
    }

    public static /* synthetic */ ToolbarGroupTransitionParams get$default(ToolbarGroupTransitionParams.Companion companion, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return get(companion, str, str2);
    }

    public static final void observe(ToolbarGroupTransitionParams toolbarGroupTransitionParams, Object obj, Function1 function1) {
    }

    public static final ToolbarGroupTransitionParams get(ToolbarGroupTransitionParams.Companion companion, String str, String str2) {
        return toolbarGroupTransitionParamsDefault;
    }
}
