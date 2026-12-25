package com.coui.appcompat.animation.touchanimation.param.olivelink;

import com.coui.appcompat.animation.touchanimation.param.DragDirection;
import com.coui.appcompat.animation.touchanimation.param.olivelink.CommonParams;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class CommonParamsExtKt {
    private static final CommonParams commonParamsDefault = new CommonParams(5.0f, DragDirection.XY, -1.0f, -1.0f, 1.2f, 350000, 15, 0.001f, 1.0E-4f, 5.0E-4f, 0.5f);

    public static final CommonParams get(CommonParams.Companion companion) {
        return commonParamsDefault;
    }

    public static final void observe(CommonParams commonParams, Object obj, Function1 function1) {
    }

    public static final CommonParams get(CommonParams.Companion companion, String str, String str2) {
        return commonParamsDefault;
    }
}
