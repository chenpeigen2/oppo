package com.coui.appcompat.anim.param;

import com.coui.appcompat.anim.param.PopupGravityMotionParams;
import com.coui.iola.SpringData;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class PopupGravityMotionParamsExtKt {
    private static final PopupGravityMotionParams popupGravityMotionParamsDefault = new PopupGravityMotionParams(30.0f, 400.0f, 130.0f, 0.35f, 0.65f, 0.0f, 0.0f, 0.0f, -1.0f, 0.001f, 0.001f, new SpringData(0.13f, 0.29f, 0.0f), new SpringData(0.2f, 0.4f, 0.0f), new SpringData(0.0f, 0.27f, 0.0f), new SpringData(0.0f, 0.26f, 0.0f), new SpringData(0.0f, 0.21f, 0.0f), new SpringData(0.0f, 0.23f, 0.0f));

    public static final PopupGravityMotionParams get(PopupGravityMotionParams.Companion companion) {
        return popupGravityMotionParamsDefault;
    }

    public static final void observe(PopupGravityMotionParams popupGravityMotionParams, Object obj, Function1 function1) {
    }

    public static final PopupGravityMotionParams get(PopupGravityMotionParams.Companion companion, String str, String str2) {
        return popupGravityMotionParamsDefault;
    }
}
