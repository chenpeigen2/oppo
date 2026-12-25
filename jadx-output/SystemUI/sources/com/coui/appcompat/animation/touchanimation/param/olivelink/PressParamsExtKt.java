package com.coui.appcompat.animation.touchanimation.param.olivelink;

import com.coui.appcompat.animation.touchanimation.param.olivelink.PressParams;
import com.coui.iola.BezierData;
import com.coui.iola.SpringData;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class PressParamsExtKt {
    private static final PressParams pressParamsDefault = new PressParams(new SpringData(0.0f, 0.25f, 0.0f), new SpringData(0.6f, 0.5f, 0.0f), new SpringData(0.0f, 0.3f, 0.0f), new SpringData(0.5f, 0.5f, 0.0f), new SpringData(0.0f, 0.2f, 0.0f), new SpringData(0.7f, 0.45f, 0.0f), 1.17f, 1.2f, 2.0f, 20, 150, 0.85f, 0.97f, 15.0f, 0.85f, 1.0f, new BezierData(0.0f, 0.0f, 0.0f, 1.0f));

    public static final PressParams get(PressParams.Companion companion) {
        return pressParamsDefault;
    }

    public static final void observe(PressParams pressParams, Object obj, Function1 function1) {
    }

    public static final PressParams get(PressParams.Companion companion, String str, String str2) {
        return pressParamsDefault;
    }
}
