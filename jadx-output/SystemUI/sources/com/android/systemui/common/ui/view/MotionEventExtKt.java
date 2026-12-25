package com.android.systemui.common.ui.view;

import android.util.MathUtils;
import android.view.MotionEvent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class MotionEventExtKt {
    public static final float rawDistanceFrom(MotionEvent motionEvent, float f, float f2) {
        return MathUtils.dist(motionEvent.getRawX(), motionEvent.getRawY(), f, f2);
    }
}
