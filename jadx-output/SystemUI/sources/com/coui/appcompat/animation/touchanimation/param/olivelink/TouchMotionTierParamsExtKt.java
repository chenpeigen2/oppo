package com.coui.appcompat.animation.touchanimation.param.olivelink;

import com.coui.appcompat.animation.touchanimation.param.olivelink.TouchMotionTierParams;
import com.coui.iola.BezierData;
import com.coui.iola.SpringData;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class TouchMotionTierParamsExtKt {
    private static final TouchMotionTierParams touchMotionTierParamsDefault = new TouchMotionTierParams(28.0f, 0.05f, 150.0f, 0.55f, new SpringData(0.15f, 0.15f, 0.0f), new SpringData(0.65f, 0.42f, 0.0f), new SpringData(0.65f, 0.45f, 0.0f), 1000.0f, 56, 100, new BezierData(0.55026454f, 0.0f, 0.8915344f, 0.18783069f), true);

    public static final TouchMotionTierParams get(TouchMotionTierParams.Companion companion) {
        return touchMotionTierParamsDefault;
    }

    public static final void observe(TouchMotionTierParams touchMotionTierParams, Object obj, Function1 function1) {
    }

    public static final TouchMotionTierParams get(TouchMotionTierParams.Companion companion, String str, String str2) {
        return touchMotionTierParamsDefault;
    }
}
