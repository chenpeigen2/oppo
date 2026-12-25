package com.android.systemui.screenshot.ui.binder;

import android.view.MotionEvent;
import com.android.systemui.screenshot.ScreenshotEvent;
import com.android.systemui.screenshot.ui.SwipeGestureListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenshotShelfViewBinder$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((Function2) obj2).invoke(ScreenshotEvent.SCREENSHOT_SWIPE_DISMISSED, (Float) obj);
                return Unit.INSTANCE;
            default:
                return Boolean.valueOf(((SwipeGestureListener) obj2).onMotionEvent((MotionEvent) obj));
        }
    }
}
