package com.coui.appcompat.animation.touchanimation;

import android.content.Context;
import com.coui.appcompat.animation.touchanimation.param.ITouchMotionTierParams;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class TouchMotionHandUpHelper {
    public static float resolveTotalDistancePx(Context context, ITouchMotionTierParams iTouchMotionTierParams) {
        TouchMotionDebugFlags touchMotionDebugFlags = TouchMotionDebugFlags.INSTANCE;
        return Math.max(TouchAnimatorParamProvider.dp2pxF(context, iTouchMotionTierParams.getMaxStretchDistance()), 1.0f);
    }
}
